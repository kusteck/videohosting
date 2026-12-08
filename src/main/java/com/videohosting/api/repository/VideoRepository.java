package com.videohosting.api.repository;

import com.videohosting.api.model.Video;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VideoRepository extends JpaRepository<Video, Integer> {
    List<Video> findByUserId(Integer userId);
    List<Video> findByCategoryId(Integer categoryId);
    List<Video> findByStatus(String status);
    List<Video> findByTitleContainingIgnoreCase(String title);
}