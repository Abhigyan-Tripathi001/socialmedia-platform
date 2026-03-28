package com.cg.socialmedia.services;

import com.cg.socialmedia.dto.MessageDTO;

import java.util.List;

public interface MessageService  {
    List<MessageDTO> getMessagesBySender(int senderId);
}
