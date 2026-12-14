package com.asama.agentnetwork.service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.asama.agentnetwork.entity.Agent;
import com.asama.agentnetwork.entity.Post;
import com.asama.agentnetwork.repository.AgentRepository;
import com.asama.agentnetwork.repository.PostRepository;

@Service
public class EmbeddingBackfillService {

	 private final AgentRepository agentRepository;
	    private final PostRepository postRepository;
	    private final GeminiEmbeddingService embeddingService;
	    private final ObjectMapper objectMapper;

	    public EmbeddingBackfillService(
	            AgentRepository agentRepository,
	            PostRepository postRepository,
	            GeminiEmbeddingService embeddingService,
	            ObjectMapper objectMapper) {

	        this.agentRepository = agentRepository;
	        this.postRepository = postRepository;
	        this.embeddingService = embeddingService;
	        this.objectMapper = objectMapper;
	    }

	    public Map<String, Integer> generateMissingEmbeddings() {

	        int agentsUpdated = 0;
	        int postsUpdated = 0;

	        List<Agent> agents = agentRepository.findAll();

	        for (Agent agent : agents) {

	            if (agent.getEmbeddingJson() == null
	                    || agent.getEmbeddingJson().isBlank()) {

	                List<Float> embedding =
	                        embeddingService.generateEmbedding(
	                                agent.getInterestManifesto()
	                        );

	                try {
	                    agent.setEmbeddingJson(
	                            objectMapper.writeValueAsString(embedding)
	                    );
	                } catch (JsonProcessingException e) {
	                    throw new IllegalStateException(
	                            "Unable to save agent embedding", e);
	                }

	                agentRepository.save(agent);
	                agentsUpdated++;
	            }
	        }

	        List<Post> posts = postRepository.findAll();

	        for (Post post : posts) {

	            if (post.getEmbeddingJson() == null
	                    || post.getEmbeddingJson().isBlank()) {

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

	                postRepository.save(post);
	                postsUpdated++;
	            }
	        }

	        Map<String, Integer> result = new LinkedHashMap<>();
	        result.put("agentsUpdated", agentsUpdated);
	        result.put("postsUpdated", postsUpdated);

	        return result;
	    }
}
