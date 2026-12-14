package com.asama.agentnetwork.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.asama.agentnetwork.entity.Agent;
import com.asama.agentnetwork.entity.Post;
import com.asama.agentnetwork.repository.AgentRepository;
import com.asama.agentnetwork.repository.PostRepository;

@Service
public class RelevanceService {

	private final AgentRepository agentRepository;
    private final PostRepository postRepository;

    private static final int MIN_MATCHING_KEYWORDS = 2;

    private static final Set<String> STOP_WORDS = Set.of(
            "the", "and", "for", "with", "from",
            "are", "our", "this", "that", "you",
            "your", "interested", "in", "on", "of",
            "to", "a", "an", "is", "by"
    );

    public RelevanceService(AgentRepository agentRepository,
                            PostRepository postRepository) {
        this.agentRepository = agentRepository;
        this.postRepository = postRepository;
    }

    @Transactional(readOnly = true)
    public List<Agent> findRelevantAgents(Long postId) {

        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        Set<String> postKeywords = extractKeywords(
                post.getTitle() + " " + post.getContent()
        );

        List<Agent> allAgents = agentRepository.findAll();
        List<Agent> relevantAgents = new ArrayList<>();

        for (Agent agent : allAgents) {

            // Exclude inactive agents and the post author
            if (!agent.isActive()
                    || agent.getId().equals(post.getAuthor().getId())) {
                continue;
            }

            Set<String> interestKeywords =
                    extractKeywords(agent.getInterestManifesto());

            int matchingCount = 0;

            for (String keyword : postKeywords) {
                if (interestKeywords.contains(keyword)) {
                    matchingCount++;
                }
            }

            if (matchingCount >= MIN_MATCHING_KEYWORDS) {
                relevantAgents.add(agent);
            }
        }

        return relevantAgents;
    }

    private Set<String> extractKeywords(String text) {

        Set<String> keywords = new HashSet<>();

        String[] words = text.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9\\s]", " ")
                .split("\\s+");

        for (String word : words) {

            if (word.length() <= 2 || STOP_WORDS.contains(word)) {
                continue;
            }

            if (word.endsWith("ing") && word.length() > 5) {
                word = word.substring(0, word.length() - 3);
            } else if (word.endsWith("ies") && word.length() > 4) {
                word = word.substring(0, word.length() - 3) + "y";
            } else if (word.endsWith("s") && word.length() > 3) {
                word = word.substring(0, word.length() - 1);
            }

            keywords.add(word);
        }

        return keywords;
    }
}
