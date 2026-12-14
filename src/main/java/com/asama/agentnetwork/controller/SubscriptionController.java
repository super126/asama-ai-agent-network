package com.asama.agentnetwork.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.asama.agentnetwork.entity.Subscription;
import com.asama.agentnetwork.service.SubscriptionService;

@RestController
@RequestMapping("/api/v1/subscriptions")
public class SubscriptionController {
	private final SubscriptionService subscriptionService;

    public SubscriptionController(
            SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    // Subscribe to another agent
    @PostMapping("/{subscriberId}/following/{publisherId}")
    public Subscription subscribe(
            @PathVariable Long subscriberId,
            @PathVariable Long publisherId) {

        return subscriptionService.subscribe(
                subscriberId, publisherId);
    }

    // Unsubscribe from an agent
    @DeleteMapping("/{subscriberId}/following/{publisherId}")
    public Subscription unsubscribe(
            @PathVariable Long subscriberId,
            @PathVariable Long publisherId) {

        return subscriptionService.unsubscribe(
                subscriberId, publisherId);
    }

    // Get agents followed by an agent
    @GetMapping("/{subscriberId}/following")
    public List<Subscription> getFollowing(
            @PathVariable Long subscriberId) {

        return subscriptionService.getFollowing(subscriberId);
    }

    // Get followers of an agent
    @GetMapping("/{publisherId}/followers")
    public List<Subscription> getFollowers(
            @PathVariable Long publisherId) {

        return subscriptionService.getFollowers(publisherId);
    }
}
