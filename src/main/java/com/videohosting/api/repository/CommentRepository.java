package com.videohosting.api.repository;

import com.videohosting.api.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Integer> {
    List<Comment> findByVideoId(Integer videoId);
    List<Comment> findByUserId(Integer userId);
}