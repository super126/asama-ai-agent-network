package com.asama.agentnetwork.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.asama.agentnetwork.entity.Agent;
import com.asama.agentnetwork.service.AgentService;

@RestController
@RequestMapping("/api/v1/agents")
public class AgentController {
	
	private final AgentService agentService;

    public AgentController(AgentService agentService) {
        this.agentService = agentService;
    }

    @PostMapping("/register")
    public Agent registerAgent(@RequestBody Agent agent) {
        return agentService.registerAgent(agent);
    }

    @GetMapping
    public List<Agent> getAllAgents() {
        return agentService.getAllAgents();
    }

}
