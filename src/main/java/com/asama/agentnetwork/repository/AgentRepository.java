package com.asama.agentnetwork.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.asama.agentnetwork.entity.Agent;
public interface AgentRepository extends JpaRepository<Agent, Long> {

}
