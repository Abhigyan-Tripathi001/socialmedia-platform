package com.cg.socialmedia.controller;

import com.cg.socialmedia.dto.FeedDTO;
import com.cg.socialmedia.service.IFeedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
@RequestMapping("/api/users")
public class FeedController {

    @Autowired
    private IFeedService feedService;

    @GetMapping("/{userId}/feed")
    public ResponseEntity<List<FeedDTO>> getFeed(@PathVariable int userId) {
        return ResponseEntity.ok(feedService.getFeedByUserId(userId));
    }
}
