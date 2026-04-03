package com.cg.socialmedia.service.impl;

import com.cg.socialmedia.dto.TrendingDTO;
import com.cg.socialmedia.entity.Post;
import com.cg.socialmedia.entity.User;
import com.cg.socialmedia.repository.PostRepository;
import com.cg.socialmedia.repository.UserRepository;
import com.cg.socialmedia.service.ITrendingService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.ActiveProfiles;

import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class TrendingServiceImplTest {

    @Autowired
    private ITrendingService trendingService;

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void setup() {
        postRepository.deleteAll();
        userRepository.deleteAll();

        User user = new User();
        user.setUserID(1);
        user.setUsername("User1");

        userRepository.save(user);

        Post p1 = new Post();
        p1.setPostID(1);
        p1.setContent("coding tutorial");
        p1.setUser(user);
        p1.setTimestamp(LocalDateTime.now());

        Post p2 = new Post();
        p2.setPostID(2);
        p2.setContent("travel blog");
        p2.setUser(user);
        p2.setTimestamp(LocalDateTime.now());

        Post p3 = new Post();
        p3.setPostID(3);
        p3.setContent("tech news");
        p3.setUser(user);
        p3.setTimestamp(LocalDateTime.now());

        postRepository.save(p1);
        postRepository.save(p2);
        postRepository.save(p3);
    }

    @Test
    void testTrendingCounts() {
        Map<String, Long> counts = trendingService.getTrendingCounts();

        assertNotNull(counts);
        assertTrue(counts.containsKey("coding"));
        assertTrue(counts.containsKey("travel"));
    }

    @Test
    void testGetPostsByTopic() {
        Pageable pageable = PageRequest.of(0, 10);

        Page<TrendingDTO> page = trendingService.getPostsByTopic("coding", pageable);

        assertNotNull(page);
        assertFalse(page.isEmpty());
    }

    @Test
    void testPaginationWorks() {
        Pageable pageable = PageRequest.of(0, 1);

        Page<TrendingDTO> page = trendingService.getPostsByTopic("coding", pageable);

        assertTrue(page.getSize() == 1);
    }
}