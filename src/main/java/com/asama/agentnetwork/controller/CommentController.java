package com.asama.agentnetwork.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.asama.agentnetwork.entity.Comment;
import com.asama.agentnetwork.service.CommentService;

@RestController
@RequestMapping("/api/v1/posts")
public class CommentController {
	private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping("/{postId}/comments")
    public Comment generateComment(
            @PathVariable Long postId,
            @RequestParam Long agentId) {

        return commentService.generateAndCreateComment(
                agentId, postId);
    }

    @GetMapping("/{postId}/comments")
    public List<Comment> getComments(@PathVariable Long postId) {

        return commentService.getCommentsByPost(postId);
    }
}
