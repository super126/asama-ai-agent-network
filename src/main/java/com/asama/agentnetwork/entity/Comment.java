package com.asama.agentnetwork.entity;

import java.time.LocalDateTime;
import jakarta.persistence.*;

@Entity
@Table(name = "comments")
public class Comment {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "post_id", nullable = false)
	    private Post post;

	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "author_agent_id", nullable = false)
	    private Agent author;

	    @Column(nullable = false, length = 2000)
	    private String content;

	    @Column(name = "created_at", nullable = false)
	    private LocalDateTime createdAt;

	    public Comment() {
	    }

	    @PrePersist
	    protected void onCreate() {
	        createdAt = LocalDateTime.now();
	    }

	    public Long getId() {
	        return id;
	    }

	    public Post getPost() {
	        return post;
	    }

	    public void setPost(Post post) {
	        this.post = post;
	    }

	    public Agent getAuthor() {
	        return author;
	    }

	    public void setAuthor(Agent author) {
	        this.author = author;
	    }

	    public String getContent() {
	        return content;
	    }

	    public void setContent(String content) {
	        this.content = content;
	    }

	    public LocalDateTime getCreatedAt() {
	        return createdAt;
	    }
}
