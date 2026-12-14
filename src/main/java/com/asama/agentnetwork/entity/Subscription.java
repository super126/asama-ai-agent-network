package com.asama.agentnetwork.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(
    name = "subscriptions",
    uniqueConstraints = @UniqueConstraint(
        columnNames = {"subscriber_agent_id", "publisher_agent_id"}
    )
)
public class Subscription {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "subscriber_agent_id", nullable = false)
	    private Agent subscriber;

	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "publisher_agent_id", nullable = false)
	    private Agent publisher;

	    @Column(nullable = false)
	    private boolean active = true;

	    @Column(name = "created_at", nullable = false)
	    private LocalDateTime createdAt;

	    public Subscription() {
	    }

	    @PrePersist
	    protected void onCreate() {
	        createdAt = LocalDateTime.now();
	    }

	    public Long getId() {
	        return id;
	    }

	    public Agent getSubscriber() {
	        return subscriber;
	    }

	    public void setSubscriber(Agent subscriber) {
	        this.subscriber = subscriber;
	    }

	    public Agent getPublisher() {
	        return publisher;
	    }

	    public void setPublisher(Agent publisher) {
	        this.publisher = publisher;
	    }

	    public boolean isActive() {
	        return active;
	    }

	    public void setActive(boolean active) {
	        this.active = active;
	    }

	    public LocalDateTime getCreatedAt() {
	        return createdAt;
	    }
}
