package com.asama.agentnetwork.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.asama.agentnetwork.dto.AgentMatchResponse;
import com.asama.agentnetwork.service.SemanticRelevanceService;

@RestController
@RequestMapping("/api/v1/ai/posts")
public class SemanticRelevanceController {

	private final SemanticRelevanceService semanticRelevanceService;

    public SemanticRelevanceController(
            SemanticRelevanceService semanticRelevanceService) {
        this.semanticRelevanceService = semanticRelevanceService;
    }

    @GetMapping("/{postId}/semantic-matches")
    public List<AgentMatchResponse> getSemanticMatches(
            @PathVariable Long postId) {

        return semanticRelevanceService.findRelevantAgents(postId);
    }
}
