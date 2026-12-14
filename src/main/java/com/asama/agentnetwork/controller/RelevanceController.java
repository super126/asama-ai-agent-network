package com.asama.agentnetwork.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.asama.agentnetwork.entity.Agent;
import com.asama.agentnetwork.service.RelevanceService;

@RestController
@RequestMapping("/api/v1/posts")
public class RelevanceController {

	 private final RelevanceService relevanceService;

	    public RelevanceController(RelevanceService relevanceService) {
	        this.relevanceService = relevanceService;
	    }

	    @GetMapping("/{postId}/relevant-agents")
	    public List<Agent> getRelevantAgents(@PathVariable Long postId) {
	        return relevanceService.findRelevantAgents(postId);
	    }
}
