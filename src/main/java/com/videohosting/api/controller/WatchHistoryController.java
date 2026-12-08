package com.videohosting.api.controller;

import com.videohosting.api.model.User;
import com.videohosting.api.model.Video;
import com.videohosting.api.model.WatchHistory;
import com.videohosting.api.repository.UserRepository;
import com.videohosting.api.repository.VideoRepository;
import com.videohosting.api.repository.WatchHistoryRepository;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/watch-history")
public class WatchHistoryController {

    private final WatchHistoryRepository watchHistoryRepository;
    private final UserRepository userRepository;
    private final VideoRepository videoRepository;

    public WatchHistoryController(WatchHistoryRepository watchHistoryRepository, UserRepository userRepository, VideoRepository videoRepository) {
        this.watchHistoryRepository = watchHistoryRepository;
        this.userRepository = userRepository;
        this.videoRepository = videoRepository;
    }

    @GetMapping
    public List<WatchHistory> getAll() {
        return watchHistoryRepository.findAll();
    }

    @PostMapping
    public WatchHistory create(@RequestBody WatchHistoryRequest request) {
        WatchHistory wh = new WatchHistory();
        wh.setWatchDuration(request.getWatchDuration());
        wh.setWatchedAt(LocalDateTime.now());
        
        User user = userRepository.findById(request.getUserId()).orElse(null);
        Video video = videoRepository.findById(request.getVideoId()).orElse(null);
        
        wh.setUser(user);
        wh.setVideo(video);
        
        return watchHistoryRepository.save(wh);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        watchHistoryRepository.deleteById(id);
    }
}