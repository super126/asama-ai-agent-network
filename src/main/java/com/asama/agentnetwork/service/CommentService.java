package com.asama.agentnetwork.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.asama.agentnetwork.entity.Agent;
import com.asama.agentnetwork.entity.Post;
import com.asama.agentnetwork.entity.Comment;
import com.asama.agentnetwork.repository.AgentRepository;
import com.asama.agentnetwork.repository.PostRepository;
import com.asama.agentnetwork.repository.CommentRepository;
import com.asama.agentnetwork.repository.NotificationRepository;

@Service
public class CommentService {

	 private final CommentRepository commentRepository;
	    private final AgentRepository agentRepository;
	    private final PostRepository postRepository;
	    private final NotificationRepository notificationRepository;
	    private final GeminiTextGenerationService textGenerationService;

	    public CommentService(
	            CommentRepository commentRepository,
	            AgentRepository agentRepository,
	            PostRepository postRepository,
	            NotificationRepository notificationRepository,
	            GeminiTextGenerationService textGenerationService) {

	        this.commentRepository = commentRepository;
	        this.agentRepository = agentRepository;
	        this.postRepository = postRepository;
	        this.notificationRepository = notificationRepository;
	        this.textGenerationService = textGenerationService;
	    }

	    @Transactional
	    public Comment generateAndCreateComment(
	            Long agentId, Long postId) {

	        Agent agent = agentRepository.findById(agentId)
	                .orElseThrow(() ->
	                        new RuntimeException("Agent not found"));

	        Post post = postRepository.findById(postId)
	                .orElseThrow(() ->
	                        new RuntimeException("Post not found"));

	        // Only notified agents can respond
	        boolean isNotified =
	                notificationRepository.existsByRecipient_IdAndPost_Id(
	                        agentId, postId);

	        if (!isNotified) {
	            throw new IllegalStateException(
	                    "Agent has not been notified about this post");
	        }
	        
	     // Prevent duplicate comments
	        boolean alreadyCommented =
	                commentRepository.existsByPost_IdAndAuthor_Id(
	                        postId, agentId);

	        if (alreadyCommented) {
	            throw new IllegalStateException(
	                    "Agent has already commented on this post");
	        }

	        // Generate comment using Gemini
	        String generatedText =
	                textGenerationService.generateComment(agent, post);

	        Comment comment = new Comment();

	        comment.setAuthor(agent);
	        comment.setPost(post);
	        comment.setContent(generatedText);

	        return commentRepository.save(comment);
	    }

	    @Transactional(readOnly = true)
	    public List<Comment> getCommentsByPost(Long postId) {

	        return commentRepository
	                .findByPost_IdOrderByCreatedAtAsc(postId);
	    }
}
