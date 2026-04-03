package com.cg.socialmedia.socialmedia.service.impl;

import com.cg.socialmedia.dto.PostDTO;
import com.cg.socialmedia.entity.Post;
import com.cg.socialmedia.entity.User;
import com.cg.socialmedia.exception.PostNotFoundException;
import com.cg.socialmedia.repository.PostRepository;
import com.cg.socialmedia.repository.UserRepository;
import com.cg.socialmedia.service.IPostService;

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
class PostServiceImplTest {

    @Autowired
    private IPostService postService;

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void setup() {
        postRepository.deleteAll();
        userRepository.deleteAll();

        User u1 = new User();
        u1.setUserID(1);
        u1.setUsername("User1");

        User u2 = new User();
        u2.setUserID(2);
        u2.setUsername("User2");

        userRepository.save(u1);
        userRepository.save(u2);

        // posts for user1
        Post p1 = new Post();
        p1.setPostID(1);
        p1.setContent("Post1");
        p1.setUser(u1);
        p1.setTimestamp(LocalDateTime.now());

        Post p2 = new Post();
        p2.setPostID(2);
        p2.setContent("Post2");
        p2.setUser(u1);
        p2.setTimestamp(LocalDateTime.now());

        // post for user2
        Post p3 = new Post();
        p3.setPostID(3);
        p3.setContent("Post3");
        p3.setUser(u2);
        p3.setTimestamp(LocalDateTime.now());

        postRepository.save(p1);
        postRepository.save(p2);
        postRepository.save(p3);
    }

    @Test
    void testGetUserPosts() {
        List<PostDTO> posts = postService.getUserPosts(1);

        assertNotNull(posts);
        assertEquals(2, posts.size());
    }

    @Test
    void testPostsBelongToCorrectUser() {
        List<PostDTO> posts = postService.getUserPosts(1);

        boolean allMatch = posts.stream()
                .allMatch(p -> p.getUsername().equals("User1"));

        assertTrue(allMatch);
    }

    @Test
    void testGetUserPostById() {
        PostDTO post = postService.getUserPostById(1, 1);

        assertEquals("Post1", post.getContent());
    }

    @Test
    void testPostIsolationBetweenUsers() {
        List<PostDTO> posts = postService.getUserPosts(1);

        boolean containsUser2Post = posts.stream()
                .anyMatch(p -> p.getUsername().equals("User2"));

        assertFalse(containsUser2Post);
    }

    @Test
    void testGetUserPosts_NotFound() {
        assertThrows(PostNotFoundException.class, () -> {
            postService.getUserPosts(99);
        });
    }
}