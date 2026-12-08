package com.videohosting.api.controller;

import lombok.Data;

@Data
public class VideoRequest {
    private String title;
    private String description;
    private String videoUrl;
    private Integer userId;
    private Integer categoryId;
}