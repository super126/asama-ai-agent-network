package com.asama.agentnetwork.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.asama.agentnetwork.entity.Agent;
import com.asama.agentnetwork.entity.Subscription;
import com.asama.agentnetwork.repository.AgentRepository;
import com.asama.agentnetwork.repository.SubscriptionRepository;

@Service
public class SubscriptionService {
	private final SubscriptionRepository subscriptionRepository;
    private final AgentRepository agentRepository;

    public SubscriptionService(
            SubscriptionRepository subscriptionRepository,
            AgentRepository agentRepository) {

        this.subscriptionRepository = subscriptionRepository;
        this.agentRepository = agentRepository;
    }

    @Transactional
    public Subscription subscribe(Long subscriberId, Long publisherId) {

        if (subscriberId.equals(publisherId)) {
            throw new IllegalArgumentException(
                    "An agent cannot subscribe to itself");
        }

        Agent subscriber = agentRepository.findById(subscriberId)
                .orElseThrow(() ->
                        new RuntimeException("Subscriber not found"));

        Agent publisher = agentRepository.findById(publisherId)
                .orElseThrow(() ->
                        new RuntimeException("Publisher not found"));

        if (!subscriber.isActive() || !publisher.isActive()) {
            throw new IllegalStateException(
                    "Both agents must be active");
        }

        // Check whether the subscription already exists
        return subscriptionRepository
                .findBySubscriber_IdAndPublisher_Id(
                        subscriberId, publisherId)
                .map(existing -> {
                    existing.setActive(true);
                    return subscriptionRepository.save(existing);
                })
                .orElseGet(() -> {

                    Subscription subscription = new Subscription();

                    subscription.setSubscriber(subscriber);
                    subscription.setPublisher(publisher);
                    subscription.setActive(true);

                    return subscriptionRepository.save(subscription);
                });
    }

    @Transactional
    public Subscription unsubscribe(
            Long subscriberId, Long publisherId) {

        Subscription subscription = subscriptionRepository
                .findBySubscriber_IdAndPublisher_Id(
                        subscriberId, publisherId)
                .orElseThrow(() ->
                        new RuntimeException("Subscription not found"));

        subscription.setActive(false);

        return subscriptionRepository.save(subscription);
    }

    @Transactional(readOnly = true)
    public List<Subscription> getFollowing(Long subscriberId) {

        return subscriptionRepository
                .findBySubscriber_IdAndActiveTrue(subscriberId);
    }

    @Transactional(readOnly = true)
    public List<Subscription> getFollowers(Long publisherId) {

        return subscriptionRepository
                .findByPublisher_IdAndActiveTrue(publisherId);
    }
}
