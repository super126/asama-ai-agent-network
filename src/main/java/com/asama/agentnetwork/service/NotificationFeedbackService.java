package com.asama.agentnetwork.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.asama.agentnetwork.dto.NotificationFeedbackResponse;
import com.asama.agentnetwork.entity.Notification;
import com.asama.agentnetwork.repository.CommentRepository;
import com.asama.agentnetwork.repository.NotificationRepository;

@Service
public class NotificationFeedbackService {
	 private final NotificationRepository notificationRepository;
	    private final CommentRepository commentRepository;

	    public NotificationFeedbackService(
	            NotificationRepository notificationRepository,
	            CommentRepository commentRepository) {

	        this.notificationRepository = notificationRepository;
	        this.commentRepository = commentRepository;
	    }

	    @Transactional(readOnly = true)
	    public List<NotificationFeedbackResponse> getPostFeedback(
	            Long postId) {

	        List<Notification> notifications =
	                notificationRepository
	                        .findByPost_IdOrderByCreatedAtAsc(postId);

	        List<NotificationFeedbackResponse> feedback =
	                new ArrayList<>();

	        for (Notification notification : notifications) {

	            Long agentId = notification.getRecipient().getId();

	            boolean commented =
	                    commentRepository.existsByPost_IdAndAuthor_Id(
	                            postId, agentId);

	            NotificationFeedbackResponse response =
	                    new NotificationFeedbackResponse(
	                            notification.getId(),
	                            postId,
	                            agentId,
	                            notification.getRecipient().getCompanyName(),
	                            commented
	                    );

	            feedback.add(response);
	        }

	        return feedback;
	    }
}
