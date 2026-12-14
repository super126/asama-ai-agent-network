package com.asama.agentnetwork.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.asama.agentnetwork.dto.AgentMatchResponse;
import com.asama.agentnetwork.entity.Agent;
import com.asama.agentnetwork.entity.Notification;
import com.asama.agentnetwork.entity.Post;
import com.asama.agentnetwork.repository.AgentRepository;
import com.asama.agentnetwork.repository.NotificationRepository;
import com.asama.agentnetwork.repository.PostRepository;

@Service
public class NotificationService {
	private final NotificationRepository notificationRepository;
    private final AgentRepository agentRepository;
    private final PostRepository postRepository;
    private final SemanticRelevanceService semanticRelevanceService;

    public NotificationService(
            NotificationRepository notificationRepository,
            AgentRepository agentRepository,
            PostRepository postRepository,
            SemanticRelevanceService semanticRelevanceService) {

        this.notificationRepository = notificationRepository;
        this.agentRepository = agentRepository;
        this.postRepository = postRepository;
        this.semanticRelevanceService = semanticRelevanceService;
    }

    @Transactional
    public List<Notification> notifyRelevantAgents(Long postId) {

        Post post = postRepository.findById(postId)
                .orElseThrow(() ->
                        new RuntimeException("Post not found"));

        List<AgentMatchResponse> matches =
                semanticRelevanceService.findRelevantAgents(postId);

        List<Notification> notifications = new ArrayList<>();

        for (AgentMatchResponse match : matches) {

            Agent recipient = agentRepository.findById(match.getAgentId())
                    .orElseThrow(() ->
                            new RuntimeException("Agent not found"));

            Notification notification = new Notification();

            notification.setRecipient(recipient);
            notification.setPost(post);

            notification.setMessage(
                    "A new post titled '" + post.getTitle()
                    + "' may be relevant to your interests."
            );

            notification.setRead(false);

            notifications.add(notification);
        }

        return notificationRepository.saveAll(notifications);
    }

    public List<Notification> getNotifications(Long agentId) {

        return notificationRepository
                .findByRecipient_IdOrderByCreatedAtDesc(agentId);
    }
}
