package com.videohosting.api.controller;

import com.videohosting.api.model.Category;
import com.videohosting.api.model.User;
import com.videohosting.api.model.Video;
import com.videohosting.api.repository.CategoryRepository;
import com.videohosting.api.repository.UserRepository;
import com.videohosting.api.repository.VideoRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/videos")
@Tag(name = "Видео", description = "Управление видео")
public class VideoController {

    private final VideoRepository videoRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public VideoController(VideoRepository videoRepository, UserRepository userRepository, CategoryRepository categoryRepository) {
        this.videoRepository = videoRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }

    @GetMapping
    @Operation(summary = "Получить все видео")
    public List<Video> getAll() {
        return videoRepository.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить видео по ID")
    public Video getById(@PathVariable Integer id) {
        return videoRepository.findById(id).orElse(null);
    }

    @GetMapping("/search")
    @Operation(summary = "Поиск по названию")
    public List<Video> search(@RequestParam String title) {
        return videoRepository.findByTitleContainingIgnoreCase(title);
    }

    @PostMapping
    @Operation(summary = "Создать видео")
    public Video create(@RequestBody VideoRequest request) {
        Video video = new Video();
        video.setTitle(request.getTitle());
        video.setDescription(request.getDescription());
        video.setVideoUrl(request.getVideoUrl());
        video.setStatus("published");
        video.setViewsCount(0L);
        video.setCreatedAt(LocalDateTime.now());

        if (request.getUserId() != null) {
            User user = userRepository.findById(request.getUserId()).orElse(null);
            video.setUser(user);
        }

        if (request.getCategoryId() != null) {
            Category category = categoryRepository.findById(request.getCategoryId()).orElse(null);
            video.setCategory(category);
        }

        return videoRepository.save(video);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить видео")
    public void delete(@PathVariable Integer id) {
        videoRepository.deleteById(id);
    }
}