package com.cg.socialmedia.socialmedia.service.impl;

import com.cg.socialmedia.dto.MessageDTO;
import com.cg.socialmedia.entity.Message;
import com.cg.socialmedia.entity.User;
import com.cg.socialmedia.exception.MessageNotFoundException;
import com.cg.socialmedia.repository.MessageRepository;
import com.cg.socialmedia.repository.UserRepository;
import com.cg.socialmedia.service.IMessageService;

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
class MessageServiceImplTest {

    @Autowired
    private IMessageService messageService;

    @Autowired
    private MessageRepository messageRepository;

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void setup() {
        messageRepository.deleteAll();
        userRepository.deleteAll();

        User u1 = new User();
        u1.setUserID(1);
        u1.setUsername("User1");

        User u2 = new User();
        u2.setUserID(2);
        u2.setUsername("User2");

        userRepository.save(u1);
        userRepository.save(u2);

        Message m1 = new Message();
        m1.setMessageID(1);
        m1.setSender(u1);
        m1.setReceiver(u2);
        m1.setMessageText("Hello");
        m1.setTimestamp(LocalDateTime.now());

        Message m2 = new Message();
        m2.setMessageID(2);
        m2.setSender(u2);
        m2.setReceiver(u1);
        m2.setMessageText("Reply");
        m2.setTimestamp(LocalDateTime.now());

        messageRepository.save(m1);
        messageRepository.save(m2);
    }

    @Test
    void testGetUserMessages() {
        List<MessageDTO> messages = messageService.getUserMessages(1);

        assertNotNull(messages);
        assertEquals(2, messages.size());
    }

    @Test
    void testMessagesContainUser() {
        List<MessageDTO> messages = messageService.getUserMessages(1);

        boolean exists = messages.stream()
                .anyMatch(m -> m.getSenderName().equals("User1") ||
                        m.getReceiverName().equals("User1"));

        assertTrue(exists);
    }

    @Test
    void testMessageNotFound() {
        assertThrows(MessageNotFoundException.class, () -> {
            messageService.getUserMessages(99);
        });
    }
}