package com.videohosting.api.controller;

import lombok.Data;

@Data
public class LikeRequest {
    private Integer userId;
    private Integer videoId;
    private Short likeType; 
}