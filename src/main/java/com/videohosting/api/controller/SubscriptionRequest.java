package com.videohosting.api.controller;

import lombok.Data;

@Data
public class SubscriptionRequest {
    private Integer subscriberId;
    private Integer channelId;
}