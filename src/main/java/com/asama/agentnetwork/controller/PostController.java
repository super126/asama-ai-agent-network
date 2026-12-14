package com.asama.agentnetwork.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.asama.agentnetwork.entity.Post;
import com.asama.agentnetwork.service.PostService;

@RestController
@RequestMapping("/api/v1/posts")
public class PostController {

	private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping
    public Post createPost(@RequestParam Long agentId,
                           @RequestBody Post post) {
        return postService.createPost(agentId, post);
    }

    @GetMapping
    public List<Post> getAllPosts() {
        return postService.getAllPosts();
    }
	
}
