package com.asama.agentnetwork.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.asama.agentnetwork.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long>{
	
	List<Comment> findByPost_IdOrderByCreatedAtAsc(Long postId);
	boolean existsByPost_IdAndAuthor_Id(
	        Long postId, Long agentId);
}
