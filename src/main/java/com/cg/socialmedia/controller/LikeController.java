package com.cg.socialmedia.controller;

import com.cg.socialmedia.dto.LikeDTO;
import com.cg.socialmedia.service.ILikeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class LikeController {

    private final ILikeService service;

    public LikeController(ILikeService service) {
        this.service = service;
    }

    //  /users/{userId}/posts/{postId}/likes
    @GetMapping("/users/{userId}/posts/{postId}/likes")
    public ResponseEntity<List<LikeDTO>> getLikes(
            @PathVariable Integer userId,
            @PathVariable Integer postId) {

        return ResponseEntity.ok(
                service.getLikesOfPost(userId, postId)
        );
    }
}