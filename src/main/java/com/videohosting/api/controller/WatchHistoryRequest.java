package com.videohosting.api.controller;

import lombok.Data;

@Data
public class WatchHistoryRequest {
    private Integer userId;
    private Integer videoId;
    private Integer watchDuration;
}