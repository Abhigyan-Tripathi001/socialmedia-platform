package com.cg.socialmedia.service.impl;

import com.cg.socialmedia.dto.TrendingDTO;
import com.cg.socialmedia.repository.TrendingRepository;
import com.cg.socialmedia.service.ITrendingService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.cg.socialmedia.exception.TrendingNotFoundException;
import java.util.Map;
import java.util.HashMap;
import java.util.List;

@Service
public class TrendingServiceImpl implements ITrendingService {

    @Autowired
    private TrendingRepository trendingRepository;

    private static final List<String> TOPICS =
            List.of("coding", "travel", "tech", "adventure");

    @Override
    public Map<String, Long> getTrendingCounts() {

        Map<String, Long> result = new HashMap<>();

        for (String topic : TOPICS) {
            long count = trendingRepository.countByKeyword(topic);
            result.put(topic, count);
        }

        return result;
    }

    @Override
    public Page<TrendingDTO> getPostsByTopic(String topic, Pageable pageable) {
        if (topic == null || !TOPICS.contains(topic.toLowerCase())) {
            throw new TrendingNotFoundException("Invalid trending topic: " + topic);
        }

        Page<TrendingDTO> result = trendingRepository.findTrendingByKeyword(topic, pageable);

        if (result.isEmpty()) {
            throw new TrendingNotFoundException("No trending posts found for topic: " + topic);
        }

        return result;
    }
}
