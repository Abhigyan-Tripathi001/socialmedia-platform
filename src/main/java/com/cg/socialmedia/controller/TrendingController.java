package com.cg.socialmedia.controller;

import com.cg.socialmedia.dto.TrendingDTO;
import com.cg.socialmedia.service.TrendingService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;

@RestController
@RequestMapping("/api/trending")
public class TrendingController {

    @Autowired
    private TrendingService trendingService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getTrendingByTopics() {
        return ResponseEntity.ok(trendingService.getTrendingByTopics());
    }

    @GetMapping("/{topic}")
    public ResponseEntity<Page<TrendingDTO>> getTrendingByTopic(
            @PathVariable String topic,
            @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(trendingService.getPostsByTopic(topic, pageable));
    }
}
