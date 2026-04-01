package com.cg.socialmedia.service.impl;

import com.cg.socialmedia.dto.MessageDTO;
import com.cg.socialmedia.entity.Message;
import com.cg.socialmedia.exception.MessageNotFoundException;
import com.cg.socialmedia.mapper.EntityMapper;
import com.cg.socialmedia.repository.MessageRepository;
import com.cg.socialmedia.service.IMessageService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageServiceImpl implements IMessageService {

    private final MessageRepository messageRepository;

    public MessageServiceImpl(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    //  /users/{userId}/messages
    @Override
    public List<MessageDTO> getUserMessages(Integer userId) {

        List<Message> messages =
                messageRepository.findBySender_UserIDOrReceiver_UserID(userId, userId);

        if (messages.isEmpty()) {
            throw new MessageNotFoundException(
                    "No messages found for user id: " + userId);
        }

        return messages.stream()
                .map(EntityMapper::toMessageDTO)
                .toList();
    }
}