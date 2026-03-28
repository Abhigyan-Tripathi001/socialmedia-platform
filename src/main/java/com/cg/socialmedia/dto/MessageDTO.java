package com.cg.socialmedia.dto;

import java.time.LocalDateTime;

public class MessageDTO {

    private int messageId;
    private int senderId;
    private int receiverId;
    private String messageText;
    private LocalDateTime timestamp;

    public MessageDTO(int messageId, int senderId, int receiverId, String messageText, LocalDateTime timestamp) {
        this.messageId = messageId;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.messageText = messageText;
        this.timestamp = timestamp;
    }

    // getters
    public int getMessageId() { return messageId; }
    public int getSenderId() { return senderId; }
    public int getReceiverId() { return receiverId; }
    public String getMessageText() { return messageText; }
    public LocalDateTime getTimestamp() { return timestamp; }
}