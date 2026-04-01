package com.cg.socialmedia.controller;

import com.cg.socialmedia.dto.PostDTO;
import com.cg.socialmedia.service.IPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PostController {

    private final IPostService service;

    public PostController(IPostService service) {
        this.service = service;
    }

    //  /users/{userId}/posts
    @GetMapping("/users/{userId}/posts")
    public ResponseEntity<List<PostDTO>> getUserPosts(@PathVariable Integer userId) {
        return ResponseEntity.ok(service.getUserPosts(userId));
    }

    //  /users/{userId}/posts/{postId}
    @GetMapping("/users/{userId}/posts/{postId}")
    public ResponseEntity<PostDTO> getUserPost(
            @PathVariable Integer userId,
            @PathVariable Integer postId) {

        return ResponseEntity.ok(service.getUserPostById(userId, postId));
    }

   
}