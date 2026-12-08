package com.videohosting.api.repository;

import com.videohosting.api.model.LikeDislike;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LikeDislikeRepository extends JpaRepository<LikeDislike, Integer> {
}