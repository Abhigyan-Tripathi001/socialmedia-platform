package com.cg.socialmedia.services;

import com.cg.socialmedia.dto.TrendingDTO;

import java.util.List;

public interface TrendingService {
    List<TrendingDTO> getTrendingPosts();
}
