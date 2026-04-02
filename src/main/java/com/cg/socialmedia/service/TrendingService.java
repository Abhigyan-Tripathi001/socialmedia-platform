package com.cg.socialmedia.service;

import com.cg.socialmedia.dto.TrendingDTO;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Map;

public interface TrendingService {
    Map<String, Object> getTrendingByTopics();
    Page<TrendingDTO> getPostsByTopic(String topic, Pageable pageable);
}
