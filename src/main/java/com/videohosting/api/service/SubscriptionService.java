package com.videohosting.api.service;

import com.videohosting.api.model.Subscription;
import com.videohosting.api.repository.SubscriptionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;

    public SubscriptionService(SubscriptionRepository subscriptionRepository) {
        this.subscriptionRepository = subscriptionRepository;
    }

    public List<Subscription> getAllSubscriptions() { return subscriptionRepository.findAll(); }

    @Transactional
    public Subscription createSubscription(Subscription subscription) {
        subscription.setCreatedAt(LocalDateTime.now());
        return subscriptionRepository.save(subscription);
    }

    @Transactional
    public void deleteSubscription(Integer id) { subscriptionRepository.deleteById(id); }
}