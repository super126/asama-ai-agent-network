package com.asama.agentnetwork.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.asama.agentnetwork.entity.Post;

public interface PostRepository extends JpaRepository<Post, Long>{

}
