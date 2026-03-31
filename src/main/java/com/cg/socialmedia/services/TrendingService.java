package com.cg.socialmedia.services;

import com.cg.socialmedia.dto.TrendingDTO;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface TrendingService {
    Page<TrendingDTO> getTrendingPosts(Pageable pageable);
}
