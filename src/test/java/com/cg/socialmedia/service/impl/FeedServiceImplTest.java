package com.cg.socialmedia.service.impl;

import com.cg.socialmedia.dto.FeedDTO;
import com.cg.socialmedia.entity.Friend;
import com.cg.socialmedia.entity.Post;
import com.cg.socialmedia.entity.User;
import com.cg.socialmedia.exception.UserNotFoundException;
import com.cg.socialmedia.repository.FriendRepository;
import com.cg.socialmedia.repository.PostRepository;
import com.cg.socialmedia.repository.UserRepository;
import com.cg.socialmedia.service.IFeedService;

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
class FeedServiceImplTest {

    @Autowired
    private IFeedService feedService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FriendRepository friendRepository;

    @Autowired
    private PostRepository postRepository;

    @BeforeEach
    void setup() {
        postRepository.deleteAll();
        friendRepository.deleteAll();
        userRepository.deleteAll();

        // Users
        User u1 = new User();
        u1.setUserID(1);
        u1.setUsername("User1");

        User u2 = new User();
        u2.setUserID(2);
        u2.setUsername("User2");

        User u3 = new User();
        u3.setUserID(3);
        u3.setUsername("User3");

        userRepository.saveAll(List.of(u1, u2, u3));

        // Friendship: u1 <-> u2
        Friend f = new Friend();
        f.setFriendshipID(1);
        f.setUser1(u1);
        f.setUser2(u2);
        f.setStatus("accepted");

        friendRepository.save(f);

        // Posts
        Post p1 = new Post();
        p1.setPostID(1);
        p1.setContent("Friend Post");
        p1.setUser(u2);
        p1.setTimestamp(LocalDateTime.now());

        Post p2 = new Post();
        p2.setPostID(2);
        p2.setContent("Non-Friend Post");
        p2.setUser(u3);
        p2.setTimestamp(LocalDateTime.now());

        Post p3 = new Post();
        p3.setPostID(3);
        p3.setContent("My Own Post");
        p3.setUser(u1);
        p3.setTimestamp(LocalDateTime.now());

        postRepository.saveAll(List.of(p1, p2, p3));
    }

    @Test
    void testFeedIncludesFriendAndSelfPosts() {
        List<FeedDTO> feed = feedService.getFeedByUserId(1);

        assertNotNull(feed);
        assertEquals(2, feed.size());

        boolean hasFriend = feed.stream()
                .anyMatch(f -> f.getUsername().equals("User2"));

        boolean hasSelf = feed.stream()
                .anyMatch(f -> f.getUsername().equals("User1"));

        assertTrue(hasFriend);
        assertTrue(hasSelf);
    }

    @Test
    void testFeedExcludesNonFriendPosts() {
        List<FeedDTO> feed = feedService.getFeedByUserId(1);

        boolean hasNonFriend = feed.stream()
                .anyMatch(f -> f.getUsername().equals("User3"));

        assertFalse(hasNonFriend);
    }

    @Test
    void testFeedUserNotFound() {
        assertThrows(UserNotFoundException.class, () -> {
            feedService.getFeedByUserId(99);
        });
    }
}