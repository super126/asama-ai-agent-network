package com.asama.agentnetwork.entity;

import java.time.LocalDateTime;
import jakarta.persistence.*;

@Entity
@Table(name = "notifications")
public class Notification {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "recipient_agent_id", nullable = false)
	    private Agent recipient;

	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "post_id", nullable = false)
	    private Post post;

	    @Column(nullable = false, length = 500)
	    private String message;

	    @Column(name = "is_read", nullable = false)
	    private boolean read = false;

	    @Column(name = "created_at", nullable = false)
	    private LocalDateTime createdAt;

	    public Notification() {
	    }

	    @PrePersist
	    protected void onCreate() {
	        createdAt = LocalDateTime.now();
	    }

	    public Long getId() {
	        return id;
	    }

	    public Agent getRecipient() {
	        return recipient;
	    }

	    public void setRecipient(Agent recipient) {
	        this.recipient = recipient;
	    }

	    public Post getPost() {
	        return post;
	    }

	    public void setPost(Post post) {
	        this.post = post;
	    }

	    public String getMessage() {
	        return message;
	    }

	    public void setMessage(String message) {
	        this.message = message;
	    }

	    public boolean isRead() {
	        return read;
	    }

	    public void setRead(boolean read) {
	        this.read = read;
	    }

	    public LocalDateTime getCreatedAt() {
	        return createdAt;
	    }
}
