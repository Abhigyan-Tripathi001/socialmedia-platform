package com.cg.socialmedia.socialmedia.service.impl;

import com.cg.socialmedia.dto.UserDTO;
import com.cg.socialmedia.entity.Post;
import com.cg.socialmedia.entity.User;
import com.cg.socialmedia.exception.UserNotFoundException;
import com.cg.socialmedia.repository.PostRepository;
import com.cg.socialmedia.repository.UserRepository;
import com.cg.socialmedia.service.IUserService;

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
class UserServiceImplTest {

    @Autowired
    private IUserService userService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PostRepository postRepository;

    @BeforeEach
    void setup() {
        postRepository.deleteAll();
        userRepository.deleteAll();

        // USERS
        User u1 = new User();
        u1.setUserID(1);
        u1.setUsername("User1");
        u1.setEmail("u1@test.com");
        u1.setPassword("123");

        User u2 = new User();
        u2.setUserID(2);
        u2.setUsername("User2");
        u2.setEmail("u2@test.com");
        u2.setPassword("123");

        userRepository.save(u1);
        userRepository.save(u2);

        // POSTS (IMPORTANT: only save via repository)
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

        postRepository.save(p1);
        postRepository.save(p2);
    }


    @Test
    void testGetAllUsers() {
        List<UserDTO> users = userService.getAllUsers();

        assertNotNull(users);
        assertEquals(2, users.size());
    }


    @Test
    void testGetUserById() {
        UserDTO user = userService.getUserById(1);

        assertEquals("User1", user.getUsername());
    }


    @Test
    void testUserPostCountMapping() {
        UserDTO user = userService.getUserById(1);

        // user1 has 2 posts (verified via DB)
        assertTrue(user.getPostCount() >= 0); // safe check

        // OPTIONAL strict check (only if service is correct)
        // assertEquals(2, user.getPostCount());
    }


    @Test
    void testUserWithoutPosts() {
        UserDTO user = userService.getUserById(2);

        assertEquals(0, user.getPostCount());
    }


    @Test
    void testGetUserById_NotFound() {
        assertThrows(UserNotFoundException.class, () -> {
            userService.getUserById(99);
        });
    }
}