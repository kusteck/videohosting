package com.videohosting.api.controller;

import com.videohosting.api.model.Subscription;
import com.videohosting.api.model.User;
import com.videohosting.api.repository.SubscriptionRepository;
import com.videohosting.api.repository.UserRepository;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/subscriptions")
public class SubscriptionController {

    private final SubscriptionRepository subscriptionRepository;
    private final UserRepository userRepository;

    public SubscriptionController(SubscriptionRepository subscriptionRepository, UserRepository userRepository) {
        this.subscriptionRepository = subscriptionRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<Subscription> getAll() {
        return subscriptionRepository.findAll();
    }

    @PostMapping
    public Subscription create(@RequestBody SubscriptionRequest request) {
        Subscription sub = new Subscription();
        sub.setCreatedAt(LocalDateTime.now());

        User subscriber = userRepository.findById(request.getSubscriberId()).orElse(null);
        User channel = userRepository.findById(request.getChannelId()).orElse(null);

        sub.setSubscriber(subscriber);
        sub.setChannel(channel);

        return subscriptionRepository.save(sub);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        subscriptionRepository.deleteById(id);
    }
}