package com.asama.agentnetwork.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.asama.agentnetwork.dto.NotificationFeedbackResponse;
import com.asama.agentnetwork.service.NotificationFeedbackService;

@RestController
@RequestMapping("/api/v1/feedback")
public class NotificationFeedbackController {
	 private final NotificationFeedbackService feedbackService;

	    public NotificationFeedbackController(
	            NotificationFeedbackService feedbackService) {
	        this.feedbackService = feedbackService;
	    }

	    @GetMapping("/posts/{postId}")
	    public List<NotificationFeedbackResponse> getPostFeedback(
	            @PathVariable Long postId) {

	        return feedbackService.getPostFeedback(postId);
	    }
}
