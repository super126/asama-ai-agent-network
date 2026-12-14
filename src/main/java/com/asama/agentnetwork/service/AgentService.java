package com.asama.agentnetwork.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.asama.agentnetwork.entity.Agent;
import com.asama.agentnetwork.repository.AgentRepository;

@Service
public class AgentService {

	private final AgentRepository agentRepository;
	private final GeminiEmbeddingService embeddingService;
    private final ObjectMapper objectMapper;

    public AgentService(AgentRepository agentRepository,
            GeminiEmbeddingService embeddingService,
            ObjectMapper objectMapper) {
        this.agentRepository = agentRepository;
        this.embeddingService = embeddingService;
        this.objectMapper = objectMapper;
    }

    public Agent registerAgent(Agent agent) {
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
                    "Unable to save agent embedding", e
            );
        }
        return agentRepository.save(agent);
    }

    public List<Agent> getAllAgents() {
        return agentRepository.findAll();
    }
}
