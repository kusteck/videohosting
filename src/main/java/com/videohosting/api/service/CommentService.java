package com.videohosting.api.service;

import com.videohosting.api.exception.ResourceNotFoundException;
import com.videohosting.api.model.Comment;
import com.videohosting.api.repository.CommentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CommentService {

    private final CommentRepository commentRepository;

    public CommentService(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    public List<Comment> getAllComments() { return commentRepository.findAll(); }

    public Comment getCommentById(Integer id) {
        return commentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Comment not found with id: " + id));
    }

    public List<Comment> getByVideoId(Integer videoId) {
        return commentRepository.findByVideoId(videoId);
    }

    @Transactional
    public Comment createComment(Comment comment) {
        comment.setCreatedAt(LocalDateTime.now());
        comment.setUpdatedAt(LocalDateTime.now());
        comment.setIsDeleted(false);
        return commentRepository.save(comment);
    }

    @Transactional
    public void deleteComment(Integer id) {
        Comment comment = getCommentById(id);
        commentRepository.delete(comment);
    }
}