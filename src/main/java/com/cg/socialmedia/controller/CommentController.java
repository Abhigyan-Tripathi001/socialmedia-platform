package com.cg.socialmedia.controller;

import com.cg.socialmedia.dto.CommentDTO;
import com.cg.socialmedia.service.ICommentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CommentController {

    private final ICommentService service;

    public CommentController(ICommentService service) {
        this.service = service;
    }

    //  /users/{userId}/posts/{postId}
    @GetMapping("/users/{userId}/posts/{postId}/comments")
    public ResponseEntity<List<CommentDTO>> getComments(
            @PathVariable Integer userId,
            @PathVariable Integer postId) {

        return ResponseEntity.ok(
                service.getCommentsOfPost(userId, postId)
        );
    }
}