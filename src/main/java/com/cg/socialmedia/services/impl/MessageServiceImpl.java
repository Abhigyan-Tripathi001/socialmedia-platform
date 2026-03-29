package com.cg.socialmedia.services.impl;

import com.cg.socialmedia.dto.MessageDTO;
import com.cg.socialmedia.entity.Message;
import com.cg.socialmedia.mapper.EntityMapper;
import com.cg.socialmedia.repository.MessageRepository;
import com.cg.socialmedia.services.MessageService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class MessageServiceImpl implements MessageService {

    private final MessageRepository repo;

    public MessageServiceImpl(MessageRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<MessageDTO> getMessagesBySender(int senderId) {
        List<Message> messages = repo.findBySenderId(senderId);

        if (messages.isEmpty()) {
            throw new RuntimeException("No messages found");
        }

        return messages.stream()
                .map(EntityMapper::toMessageDTO)
                .toList();
    }
}
