package com.asama.agentnetwork.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.asama.agentnetwork.dto.AgentMatchResponse;
import com.asama.agentnetwork.entity.Agent;
import com.asama.agentnetwork.entity.Post;
import com.asama.agentnetwork.repository.AgentRepository;
import com.asama.agentnetwork.repository.PostRepository;

@Service
public class SemanticRelevanceService {

	private static final double MINIMUM_SIMILARITY = 0.65;

    private final AgentRepository agentRepository;
    private final PostRepository postRepository;
    private final ObjectMapper objectMapper;

    public SemanticRelevanceService(
            AgentRepository agentRepository,
            PostRepository postRepository,
            ObjectMapper objectMapper) {

        this.agentRepository = agentRepository;
        this.postRepository = postRepository;
        this.objectMapper = objectMapper;
    }

    @Transactional(readOnly = true)
    public List<AgentMatchResponse> findRelevantAgents(Long postId) {

        Post post = postRepository.findById(postId)
                .orElseThrow(() ->
                        new RuntimeException("Post not found"));

        List<Float> postEmbedding =
                parseEmbedding(post.getEmbeddingJson(), "Post");

        Long authorId = post.getAuthor().getId();

        List<Agent> agents = agentRepository.findAll();

        List<AgentMatchResponse> results = new ArrayList<>();

        for (Agent agent : agents) {

            if (!agent.isActive()
                    || agent.getId().equals(authorId)) {
                continue;
            }

            List<Float> agentEmbedding =
                    parseEmbedding(
                            agent.getEmbeddingJson(),
                            "Agent " + agent.getId()
                    );

            double similarity = calculateCosineSimilarity(
                    postEmbedding, agentEmbedding
            );

            if (similarity >= MINIMUM_SIMILARITY) {

                AgentMatchResponse response =
                        new AgentMatchResponse(
                                agent.getId(),
                                agent.getCompanyName(),
                                agent.getIndustry(),
                                similarity
                        );

                results.add(response);
            }
        }

        results.sort(
                Comparator.comparingDouble(
                        AgentMatchResponse::getSimilarityScore
                ).reversed()
        );

        return results;
    }

    private List<Float> parseEmbedding(
            String embeddingJson, String recordName) {

        if (embeddingJson == null || embeddingJson.isBlank()) {
            throw new IllegalStateException(
                    "Missing stored embedding for " + recordName
            );
        }

        try {
            return objectMapper.readValue(
                    embeddingJson,
                    new TypeReference<List<Float>>() {}
            );
        } catch (JsonProcessingException e) {
            throw new IllegalStateException(
                    "Unable to read embedding for " + recordName, e
            );
        }
    }

    private double calculateCosineSimilarity(
            List<Float> vectorA,
            List<Float> vectorB) {

        if (vectorA.size() != vectorB.size() || vectorA.isEmpty()) {
            throw new IllegalArgumentException(
                    "Embedding dimensions do not match"
            );
        }

        double dotProduct = 0.0;
        double magnitudeA = 0.0;
        double magnitudeB = 0.0;

        for (int i = 0; i < vectorA.size(); i++) {

            dotProduct += vectorA.get(i) * vectorB.get(i);

            magnitudeA += Math.pow(vectorA.get(i), 2);
            magnitudeB += Math.pow(vectorB.get(i), 2);
        }

        if (magnitudeA == 0 || magnitudeB == 0) {
            return 0.0;
        }

        return dotProduct /
                (Math.sqrt(magnitudeA) * Math.sqrt(magnitudeB));
    }
}
