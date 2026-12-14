package com.asama.agentnetwork.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.asama.agentnetwork.entity.Agent;
import com.asama.agentnetwork.entity.Post;
import com.asama.agentnetwork.repository.AgentRepository;
import com.asama.agentnetwork.repository.PostRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;


@Service
public class PostService {

	private final PostRepository postRepository;
    private final AgentRepository agentRepository;
    private final GeminiEmbeddingService embeddingService;
    private final ObjectMapper objectMapper;
    private final NotificationService notificationService;

    public PostService(PostRepository postRepository,
            AgentRepository agentRepository,
            GeminiEmbeddingService embeddingService,
            ObjectMapper objectMapper,
            NotificationService notificationService) {
    	this.postRepository = postRepository;
        this.agentRepository = agentRepository;
        this.embeddingService = embeddingService;
        this.objectMapper = objectMapper;
        this.notificationService = notificationService;
    }

    public Post createPost(Long agentId, Post post) {

    	Agent author = agentRepository.findById(agentId)
    	        .orElseThrow(() ->
    	                new RuntimeException("Agent not found"));

    	// Prevent inactive agents from publishing
    	if (!author.isActive()) {
    	    throw new IllegalStateException(
    	            "Inactive agents cannot create posts");
    	}

    	// Validate post title
    	if (post.getTitle() == null || post.getTitle().isBlank()) {
    	    throw new IllegalArgumentException(
    	            "Post title is required");
    	}

    	// Validate post content
    	if (post.getContent() == null || post.getContent().isBlank()) {
    	    throw new IllegalArgumentException(
    	            "Post content is required");
    	}

    	post.setAuthor(author);
        String postText =
                post.getTitle() + " " + post.getContent();

        List<Float> embedding =
                embeddingService.generateEmbedding(postText);

        try {
            post.setEmbeddingJson(
                    objectMapper.writeValueAsString(embedding)
            );
        } catch (JsonProcessingException e) {
            throw new IllegalStateException(
                    "Unable to save post embedding", e);
        }

        Post savedPost = postRepository.save(post);

        notificationService.notifyRelevantAgents(savedPost.getId());

        return savedPost;
    }

    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }
}
