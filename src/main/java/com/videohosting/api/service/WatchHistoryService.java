package com.videohosting.api.service;

import com.videohosting.api.model.WatchHistory;
import com.videohosting.api.repository.WatchHistoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class WatchHistoryService {

    private final WatchHistoryRepository watchHistoryRepository;

    public WatchHistoryService(WatchHistoryRepository watchHistoryRepository) {
        this.watchHistoryRepository = watchHistoryRepository;
    }

    public List<WatchHistory> getAllWatchHistory() { return watchHistoryRepository.findAll(); }

    @Transactional
    public WatchHistory createWatchHistory(WatchHistory wh) {
        wh.setWatchedAt(LocalDateTime.now());
        return watchHistoryRepository.save(wh);
    }

    @Transactional
    public void deleteWatchHistory(Integer id) { watchHistoryRepository.deleteById(id); }
}