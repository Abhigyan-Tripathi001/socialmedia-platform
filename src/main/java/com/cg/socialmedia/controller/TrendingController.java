package com.cg.socialmedia.controller;

import com.cg.socialmedia.dto.TrendingDTO;
import com.cg.socialmedia.service.ITrendingService;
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
    private ITrendingService trendingService;

    @GetMapping
    public ResponseEntity<Map<String, Long>> getTrendingCounts() {
        return ResponseEntity.ok(trendingService.getTrendingCounts());
    }

    @GetMapping("/{topic}")
    public ResponseEntity<Page<TrendingDTO>> getPostsByTopic(
            @PathVariable String topic,
            @PageableDefault(size = 5) Pageable pageable) {

        return ResponseEntity.ok(
                trendingService.getPostsByTopic(topic, pageable)
        );
    }
}
