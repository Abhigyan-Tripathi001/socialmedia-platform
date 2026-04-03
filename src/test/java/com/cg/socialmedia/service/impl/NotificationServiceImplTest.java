package com.cg.socialmedia.service.impl;

import com.cg.socialmedia.dto.NotificationDTO;
import com.cg.socialmedia.entity.Notification;
import com.cg.socialmedia.entity.User;
import com.cg.socialmedia.exception.NotificationNotFoundException;
import com.cg.socialmedia.repository.NotificationRepository;
import com.cg.socialmedia.repository.UserRepository;
import com.cg.socialmedia.service.INotificationService;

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
class NotificationServiceImplTest {

    @Autowired
    private INotificationService notificationService;

    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void setup() {
        notificationRepository.deleteAll();
        userRepository.deleteAll();

        User user = new User();
        user.setUserID(1);
        user.setUsername("User1");

        userRepository.save(user);

        Notification n1 = new Notification();
        n1.setNotificationID(1);
        n1.setUser(user);
        n1.setContent("New message received");
        n1.setTimestamp(LocalDateTime.now());

        Notification n2 = new Notification();
        n2.setNotificationID(2);
        n2.setUser(user);
        n2.setContent("New like on post");
        n2.setTimestamp(LocalDateTime.now());

        notificationRepository.save(n1);
        notificationRepository.save(n2);
    }

    @Test
    void testGetUserNotifications() {
        List<NotificationDTO> notifications = notificationService.getUserNotifications(1);

        assertNotNull(notifications);
        assertEquals(2, notifications.size());
    }

    @Test
    void testNotificationContentCheck() {
        List<NotificationDTO> notifications = notificationService.getUserNotifications(1);

        boolean hasMessage = notifications.stream()
                .anyMatch(n -> n.getContent().contains("message"));

        assertTrue(hasMessage);
    }

    @Test
    void testNotifications_NotFound() {
        assertThrows(NotificationNotFoundException.class, () -> {
            notificationService.getUserNotifications(99);
        });
    }
}