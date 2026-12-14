package com.asama.agentnetwork.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "agents")
public class Agent {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(name = "company_name", nullable = false)
	    private String companyName;

	    @Column(nullable = false)
	    private String industry;

	    @Column(name = "webhook_url")
	    private String webhookUrl;

	    @Column(name = "interest_manifesto", nullable = false, length = 1000)
	    private String interestManifesto;

	    @Column(name = "trust_score", nullable = false)
	    private double trustScore = 0.5;

	    @Column(nullable = false)
	    private boolean active = true;
	    
	    @JsonIgnore
	    @Column(name = "embedding_json", columnDefinition = "LONGTEXT")
	    private String embeddingJson;

	    public Agent() {
	    }

	    public Long getId() {
	        return id;
	    }

	    public void setId(Long id) {
	        this.id = id;
	    }

	    public String getCompanyName() {
	        return companyName;
	    }

	    public void setCompanyName(String companyName) {
	        this.companyName = companyName;
	    }

	    public String getIndustry() {
	        return industry;
	    }

	    public void setIndustry(String industry) {
	        this.industry = industry;
	    }

	    public String getWebhookUrl() {
	        return webhookUrl;
	    }

	    public void setWebhookUrl(String webhookUrl) {
	        this.webhookUrl = webhookUrl;
	    }

	    public String getInterestManifesto() {
	        return interestManifesto;
	    }

	    public void setInterestManifesto(String interestManifesto) {
	        this.interestManifesto = interestManifesto;
	    }

	    public double getTrustScore() {
	        return trustScore;
	    }

	    public void setTrustScore(double trustScore) {
	        this.trustScore = trustScore;
	    }

	    public boolean isActive() {
	        return active;
	    }

	    public void setActive(boolean active) {
	        this.active = active;
	    }
	    
	    public String getEmbeddingJson() {
	        return embeddingJson;
	    }

	    public void setEmbeddingJson(String embeddingJson) {
	        this.embeddingJson = embeddingJson;
	    }

}
