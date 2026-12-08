package com.videohosting.api.controller;

import com.videohosting.api.model.LikeDislike;
import com.videohosting.api.model.User;
import com.videohosting.api.model.Video;
import com.videohosting.api.repository.LikeDislikeRepository;
import com.videohosting.api.repository.UserRepository;
import com.videohosting.api.repository.VideoRepository;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/likes")
public class LikeDislikeController {

    private final LikeDislikeRepository likeRepository;
    private final UserRepository userRepository;
    private final VideoRepository videoRepository;

    public LikeDislikeController(LikeDislikeRepository likeRepository, UserRepository userRepository, VideoRepository videoRepository) {
        this.likeRepository = likeRepository;
        this.userRepository = userRepository;
        this.videoRepository = videoRepository;
    }

    @GetMapping
    public List<LikeDislike> getAll() {
        return likeRepository.findAll();
    }

    @PostMapping
    public LikeDislike createOrUpdate(@RequestBody LikeRequest request) {
        LikeDislike existing = likeRepository.findAll().stream()
            .filter(l -> l.getUser().getId().equals(request.getUserId()) && 
                         l.getVideo().getId().equals(request.getVideoId()))
            .findFirst().orElse(null);

        if (existing != null) {
            if (existing.getLikeType().equals(request.getLikeType())) {
                likeRepository.delete(existing);
                return null;
            } else {
                existing.setLikeType(request.getLikeType());
                existing.setCreatedAt(LocalDateTime.now());
                return likeRepository.save(existing);
            }
        }

        LikeDislike like = new LikeDislike();
        like.setLikeType(request.getLikeType());
        like.setCreatedAt(LocalDateTime.now());

        User user = userRepository.findById(request.getUserId()).orElse(null);
        Video video = videoRepository.findById(request.getVideoId()).orElse(null);
        
        like.setUser(user);
        like.setVideo(video);

        return likeRepository.save(like);
    }
}