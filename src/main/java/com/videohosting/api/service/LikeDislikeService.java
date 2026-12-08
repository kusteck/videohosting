package com.videohosting.api.service;

import com.videohosting.api.model.LikeDislike;
import com.videohosting.api.repository.LikeDislikeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LikeDislikeService {

    private final LikeDislikeRepository likeDislikeRepository;

    public LikeDislikeService(LikeDislikeRepository likeDislikeRepository) {
        this.likeDislikeRepository = likeDislikeRepository;
    }

    public List<LikeDislike> getAllLikes() { return likeDislikeRepository.findAll(); }

    @Transactional
    public LikeDislike createLike(LikeDislike like) {
        like.setCreatedAt(LocalDateTime.now());
        return likeDislikeRepository.save(like);
    }

    @Transactional
    public void deleteLike(Integer id) { likeDislikeRepository.deleteById(id); }
}