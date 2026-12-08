package com.videohosting.api.controller;

import com.videohosting.api.model.Role;
import com.videohosting.api.model.User;
import com.videohosting.api.repository.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@Tag(name = "Пользователи", description = "Управление пользователями")
public class UserController {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final VideoRepository videoRepository;
    private final CommentRepository commentRepository;
    private final LikeDislikeRepository likeDislikeRepository;
    private final WatchHistoryRepository watchHistoryRepository;

    public UserController(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder,
                          VideoRepository videoRepository, CommentRepository commentRepository, 
                          LikeDislikeRepository likeDislikeRepository, WatchHistoryRepository watchHistoryRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.videoRepository = videoRepository;
        this.commentRepository = commentRepository;
        this.likeDislikeRepository = likeDislikeRepository;
        this.watchHistoryRepository = watchHistoryRepository;
    }

    @GetMapping
    @Operation(summary = "Получить всех пользователей")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить пользователя по ID")
    public User getUserById(@PathVariable Integer id) {
        return userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found: " + id));
    }

    @GetMapping("/username/{username}")
    @Operation(summary = "Получить пользователя по имени")
    public User getUserByUsername(@PathVariable String username) {
        return userRepository.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found: " + username));
    }

    @PostMapping
    @Operation(summary = "Создать пользователя")
    public User createUser(@RequestBody User user) {
        if (user.getPasswordHash() != null && !user.getPasswordHash().startsWith("$2a$")) {
            user.setPasswordHash(passwordEncoder.encode(user.getPasswordHash()));
        }

        Role defaultRole = roleRepository.findByName("USER").orElse(null);
        user.setRole(defaultRole);
        user.setIsActive(true);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить пользователя")
    public User updateUser(@PathVariable Integer id, @RequestBody User userDetails) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found: " + id));

        user.setUsername(userDetails.getUsername());
        user.setEmail(userDetails.getEmail());

        if (userDetails.getPasswordHash() != null && !userDetails.getPasswordHash().isEmpty()
                && !userDetails.getPasswordHash().startsWith("$2a$")) {
            user.setPasswordHash(passwordEncoder.encode(userDetails.getPasswordHash()));
        }

        if (userDetails.getRole() != null && userDetails.getRole().getName() != null) {
            Role role = roleRepository.findByName(userDetails.getRole().getName()).orElse(null);
            if (role != null) {
                user.setRole(role);
            }
        }

        user.setUpdatedAt(LocalDateTime.now());
        return userRepository.save(user);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить пользователя")
    public void deleteUser(@PathVariable Integer id) {
        // Очищаем зависимости, чтобы БД не выдавала ошибку
        likeDislikeRepository.deleteAll(likeDislikeRepository.findAll().stream()
            .filter(l -> l.getUser() != null && l.getUser().getId().equals(id)).toList());

        commentRepository.deleteAll(commentRepository.findAll().stream()
            .filter(c -> c.getUser() != null && c.getUser().getId().equals(id)).toList());

        watchHistoryRepository.deleteAll(watchHistoryRepository.findAll().stream()
            .filter(w -> w.getUser() != null && w.getUser().getId().equals(id)).toList());

        videoRepository.deleteAll(videoRepository.findAll().stream()
            .filter(v -> v.getUser() != null && v.getUser().getId().equals(id)).toList());

        userRepository.deleteById(id);
    }
}