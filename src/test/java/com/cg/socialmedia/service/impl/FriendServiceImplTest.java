package com.cg.socialmedia.service.impl;

import com.cg.socialmedia.dto.FriendDTO;
import com.cg.socialmedia.entity.Friend;
import com.cg.socialmedia.entity.User;
import com.cg.socialmedia.exception.FriendNotFoundException;
import com.cg.socialmedia.repository.FriendRepository;
import com.cg.socialmedia.repository.UserRepository;
import com.cg.socialmedia.service.IFriendService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import jakarta.transaction.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class FriendServiceImplTest {

    @Autowired
    private IFriendService friendService;

    @Autowired
    private FriendRepository friendRepository;

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void setup() {
        friendRepository.deleteAll();
        userRepository.deleteAll();

        // create users
        User u1 = new User();
        u1.setUserID(1);
        u1.setUsername("User1");

        User u2 = new User();
        u2.setUserID(2);
        u2.setUsername("User2");

        User u3 = new User();
        u3.setUserID(3);
        u3.setUsername("User3");

        userRepository.save(u1);
        userRepository.save(u2);
        userRepository.save(u3);

        // create friendships
        Friend f1 = new Friend();
        f1.setFriendshipID(1);
        f1.setUser1(u1);
        f1.setUser2(u2);
        f1.setStatus("accepted");

        Friend f2 = new Friend();
        f2.setFriendshipID(2);
        f2.setUser1(u3);
        f2.setUser2(u1);
        f2.setStatus("accepted");

        friendRepository.save(f1);
        friendRepository.save(f2);
    }

    @Test
    void testGetUserFriends_BothDirections() {
        List<FriendDTO> friends = friendService.getUserFriends(1);
        assertNotNull(friends);
        assertEquals(2, friends.size());
    }

    @Test
    void testGetUserFriends_CheckNames() {
        List<FriendDTO> friends = friendService.getUserFriends(1);

        boolean foundUser2 = friends.stream()
                .anyMatch(f -> f.getUser2Name().equals("User2"));

        boolean foundUser3 = friends.stream()
                .anyMatch(f -> f.getUser1Name().equals("User3"));

        assertTrue(foundUser2);
        assertTrue(foundUser3);
    }

    @Test
    void testGetUserFriends_NotFound() {
        assertThrows(FriendNotFoundException.class, () -> {
            friendService.getUserFriends(99);
        });
    }
}