package com.asama.agentnetwork.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.asama.agentnetwork.entity.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Long>{
	List<Notification> findByRecipient_IdOrderByCreatedAtDesc(Long agentId);
	boolean existsByRecipient_IdAndPost_Id(Long agentId, Long postId);
	List<Notification> findByPost_IdOrderByCreatedAtAsc(Long postId);
}
