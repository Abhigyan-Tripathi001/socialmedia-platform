package com.cg.socialmedia.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "messages")
public class Message {

    @Id
    @Column(name = "messageID")
    private int messageId;

    @Column(name = "senderID")
    private int senderId;

    @Column(name = "receiverID")
    private int receiverId;

    @Column(name="message_text")
    private String messageText;

    @Column(name="timestamp")
    private LocalDateTime timestamp;

    // Constructors, Getters, Setters
    public Message() {
        // TODO Auto-generated constructor stub
    }

    public Message(int messageId, int senderId, int receiverId, String messageText, LocalDateTime timestamp) {
        super();
        this.messageId = messageId;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.messageText = messageText;
        this.timestamp = timestamp;
    }

    public int getMessageId() {
        return messageId;
    }

    public void setMessageId(int messageId) {
        this.messageId = messageId;
    }

    public int getSenderId() {
        return senderId;
    }

    public void setSenderId(int senderId) {
        this.senderId = senderId;
    }

    public int getReceiverId() {
        return receiverId;
    }

    public void setReceiverId(int receiverId) {
        this.receiverId = receiverId;
    }

    public String getMessageText() {
        return messageText;
    }

    public void setMessageText(String messageText) {
        this.messageText = messageText;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

}