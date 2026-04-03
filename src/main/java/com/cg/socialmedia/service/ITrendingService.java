package com.cg.socialmedia.service;

import com.cg.socialmedia.dto.TrendingDTO;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Map;

public interface ITrendingService {

    Map<String, Long> getTrendingCounts();

    Page<TrendingDTO> getPostsByTopic(String topic, Pageable pageable);
}