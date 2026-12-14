package com.asama.agentnetwork.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "posts")
public class Post {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(nullable = false, length = 150)
	    private String title;

	    @Column(nullable = false, length = 5000)
	    private String content;

	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "author_id", nullable = false)
	    private Agent author;

	    @Column(name = "created_at", nullable = false)
	    private LocalDateTime createdAt;

	    @Column(name = "expires_at")
	    private LocalDateTime expiresAt;

	    public Post() {
	    }

	    @PrePersist
	    protected void onCreate() {
	        createdAt = LocalDateTime.now();
	    }
	    
	    @JsonIgnore
	    @Column(name = "embedding_json", columnDefinition = "LONGTEXT")
	    private String embeddingJson;

	    public Long getId() {
	        return id;
	    }

	    public void setId(Long id) {
	        this.id = id;
	    }

	    public String getTitle() {
	        return title;
	    }

	    public void setTitle(String title) {
	        this.title = title;
	    }

	    public String getContent() {
	        return content;
	    }

	    public void setContent(String content) {
	        this.content = content;
	    }

	    public Agent getAuthor() {
	        return author;
	    }

	    public void setAuthor(Agent author) {
	        this.author = author;
	    }

	    public LocalDateTime getCreatedAt() {
	        return createdAt;
	    }

	    public LocalDateTime getExpiresAt() {
	        return expiresAt;
	    }

	    public void setExpiresAt(LocalDateTime expiresAt) {
	        this.expiresAt = expiresAt;
	    }
	    
	    public String getEmbeddingJson() {
	        return embeddingJson;
	    }

	    public void setEmbeddingJson(String embeddingJson) {
	        this.embeddingJson = embeddingJson;
	    }
}
