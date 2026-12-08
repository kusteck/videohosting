package com.videohosting.api.repository;

import com.videohosting.api.model.WatchHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WatchHistoryRepository extends JpaRepository<WatchHistory, Integer> {
}