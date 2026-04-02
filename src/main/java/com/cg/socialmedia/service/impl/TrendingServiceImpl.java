package com.cg.socialmedia.service.impl;

import com.cg.socialmedia.dto.TrendingDTO;
import com.cg.socialmedia.repository.TrendingRepository;
import com.cg.socialmedia.service.TrendingService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.socialmedia.mapper.EntityMapper;
import org.springframework.data.domain.PageRequest;
import java.util.Map;
import java.util.HashMap;
import java.util.List;

@Service
public class TrendingServiceImpl implements TrendingService {

    @Autowired
    private TrendingRepository trendingRepository;

    @Override
    public Map<String, Object> getTrendingByTopics() {
        String[] topics = {"coding", "travel", "fitness", "tech"};
        Map<String, Object> result = new HashMap<>();

        for (String topic : topics) {
            long total = trendingRepository.countByKeyword(topic);
            List<TrendingDTO> posts = trendingRepository.findTrendingByKeyword(topic, PageRequest.of(0, 10))
                    .getContent();

            Map<String, Object> topicInfo = new HashMap<>();
            topicInfo.put("total", total);
            topicInfo.put("posts", posts);
            result.put(topic, topicInfo);
        }
        return result;
    }

    @Override
    public Page<TrendingDTO> getPostsByTopic(String topic, Pageable pageable) {
        return trendingRepository.findTrendingByKeyword(topic, pageable);
    }
}
