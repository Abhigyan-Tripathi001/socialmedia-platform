package com.cg.socialmedia.services.impl;

import com.cg.socialmedia.dto.TrendingDTO;
import com.cg.socialmedia.repository.TrendingRepository;
import com.cg.socialmedia.services.TrendingService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrendingServiceImpl implements TrendingService {

    @Autowired
    private TrendingRepository trendingRepository;

    @Override
    public Page<TrendingDTO> getTrendingPosts(Pageable pageable) {
        return trendingRepository.findTrendingPosts(pageable);
    }
}
