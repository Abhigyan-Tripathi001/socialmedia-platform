package com.cg.socialmedia.service.impl;

import com.cg.socialmedia.dto.LikeDTO;
import com.cg.socialmedia.entity.Like;
import com.cg.socialmedia.entity.Post;
import com.cg.socialmedia.entity.User;
import com.cg.socialmedia.exception.LikeNotFoundException;
import com.cg.socialmedia.repository.LikeRepository;
import com.cg.socialmedia.repository.PostRepository;
import com.cg.socialmedia.repository.UserRepository;
import com.cg.socialmedia.service.ILikeService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class LikeServiceImplTest {

    @Autowired
    private ILikeService likeService;

    @Autowired
    private LikeRepository likeRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PostRepository postRepository;

    @BeforeEach
    void setup() {
        likeRepository.deleteAll();
        postRepository.deleteAll();
        userRepository.deleteAll();

        User user1 = new User();
        user1.setUserID(1);
        user1.setUsername("User1");

        User user2 = new User();
        user2.setUserID(2);
        user2.setUsername("User2");

        userRepository.save(user1);
        userRepository.save(user2);

        Post post = new Post();
        post.setPostID(1);
        post.setContent("Test Post");
        post.setUser(user1);
        post.setTimestamp(LocalDateTime.now());

        postRepository.save(post);

        Like l1 = new Like();
        l1.setLikeID(1);
        l1.setUser(user1);
        l1.setPost(post);
        l1.setTimestamp(LocalDateTime.now());

        Like l2 = new Like();
        l2.setLikeID(2);
        l2.setUser(user2);
        l2.setPost(post);
        l2.setTimestamp(LocalDateTime.now());

        likeRepository.save(l1);
        likeRepository.save(l2);
    }

    @Test
    void testGetLikesOfPost() {
        List<LikeDTO> likes = likeService.getLikesOfPost(1, 1);

        assertNotNull(likes);
        assertEquals(2, likes.size());
    }

    @Test
    void testLikeUserMapping() {
        List<LikeDTO> likes = likeService.getLikesOfPost(1, 1);

        boolean hasUser1 = likes.stream()
                .anyMatch(l -> l.getUsername().equals("User1"));

        boolean hasUser2 = likes.stream()
                .anyMatch(l -> l.getUsername().equals("User2"));

        assertTrue(hasUser1);
        assertTrue(hasUser2);
    }

    @Test
    void testLikes_NotFound() {
        assertThrows(LikeNotFoundException.class, () -> {
            likeService.getLikesOfPost(1, 99);
        });
    }
}