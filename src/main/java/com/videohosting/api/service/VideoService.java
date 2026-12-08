package com.videohosting.api.service;

import com.videohosting.api.exception.ResourceNotFoundException;
import com.videohosting.api.model.Video;
import com.videohosting.api.repository.VideoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class VideoService {

    private final VideoRepository videoRepository;

    public VideoService(VideoRepository videoRepository) {
        this.videoRepository = videoRepository;
    }

    public List<Video> getAllVideos() { return videoRepository.findAll(); }

    public Video getVideoById(Integer id) {
        return videoRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Video not found with id: " + id));
    }

    public List<Video> searchByTitle(String title) {
        return videoRepository.findByTitleContainingIgnoreCase(title);
    }

    @Transactional
    public Video createVideo(Video video) {
        video.setCreatedAt(LocalDateTime.now());
        video.setViewsCount(0L);
        video.setStatus("pending");
        return videoRepository.save(video);
    }

    @Transactional
    public Video updateVideo(Integer id, Video videoDetails) {
        Video video = getVideoById(id);
        video.setTitle(videoDetails.getTitle());
        video.setDescription(videoDetails.getDescription());
        video.setVideoUrl(videoDetails.getVideoUrl());
        video.setThumbnailUrl(videoDetails.getThumbnailUrl());
        video.setDuration(videoDetails.getDuration());
        if (videoDetails.getCategory() != null) {
            video.setCategory(videoDetails.getCategory());
        }
        return videoRepository.save(video);
    }

    @Transactional
    public void deleteVideo(Integer id) {
        Video video = getVideoById(id);
        videoRepository.delete(video);
    }
}