package com.asama.agentnetwork.dto;

public class AgentMatchResponse {

	private Long agentId;
    private String companyName;
    private String industry;
    private double similarityScore;

    public AgentMatchResponse(Long agentId, String companyName,
                              String industry, double similarityScore) {
        this.agentId = agentId;
        this.companyName = companyName;
        this.industry = industry;
        this.similarityScore = similarityScore;
    }

    public Long getAgentId() {
        return agentId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getIndustry() {
        return industry;
    }

    public double getSimilarityScore() {
        return similarityScore;
    }
}
