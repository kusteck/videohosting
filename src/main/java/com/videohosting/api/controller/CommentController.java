package com.videohosting.api.controller;

import com.videohosting.api.model.Comment;
import com.videohosting.api.model.User;
import com.videohosting.api.model.Video;
import com.videohosting.api.repository.CommentRepository;
import com.videohosting.api.repository.UserRepository;
import com.videohosting.api.repository.VideoRepository;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final VideoRepository videoRepository;

    public CommentController(CommentRepository commentRepository, UserRepository userRepository, VideoRepository videoRepository) {
        this.commentRepository = commentRepository;
        this.userRepository = userRepository;
        this.videoRepository = videoRepository;
    }

    @GetMapping
    public List<Comment> getAll() {
        return commentRepository.findAll();
    }

    @PostMapping
    public Comment create(@RequestBody CommentRequest request) {
        Comment comment = new Comment();
        comment.setContent(request.getContent());
        comment.setCreatedAt(LocalDateTime.now());
        comment.setUpdatedAt(LocalDateTime.now());
        comment.setIsDeleted(false);

        if (request.getUserId() != null) {
            User user = userRepository.findById(request.getUserId()).orElse(null);
            comment.setUser(user);
        }
        if (request.getVideoId() != null) {
            Video video = videoRepository.findById(request.getVideoId()).orElse(null);
            comment.setVideo(video);
        }

        return commentRepository.save(comment);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        commentRepository.deleteById(id);
    }
}