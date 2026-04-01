package com.cg.socialmedia.service;

import com.cg.socialmedia.dto.TrendingDTO;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TrendingService {
    Page<TrendingDTO> getTrendingPosts(Pageable pageable);
}
