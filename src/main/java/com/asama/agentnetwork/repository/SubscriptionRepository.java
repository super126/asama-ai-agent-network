package com.asama.agentnetwork.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.asama.agentnetwork.entity.Subscription;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long>{
	Optional<Subscription> findBySubscriber_IdAndPublisher_Id(
            Long subscriberId, Long publisherId);

    List<Subscription> findBySubscriber_IdAndActiveTrue(
            Long subscriberId);

    List<Subscription> findByPublisher_IdAndActiveTrue(
            Long publisherId);
}
