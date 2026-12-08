package com.videohosting.api.controller;

import lombok.Data;

@Data
public class CommentRequest {
    private String content;
    private Integer userId;
    private Integer videoId;
}