package com.cg.socialmedia.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "messages")
public class Message {

    @Id
    @Column(name = "messageID")
    private Integer messageID;

    @Column(name = "message_text")
    private String messageText;

    private LocalDateTime timestamp;


    @ManyToOne
    @JoinColumn(name = "senderID")
    private User sender;


    @ManyToOne
    @JoinColumn(name = "receiverID")
    private User receiver;

    public Message() {
        // TODO Auto-generated constructor stub
    }

    public Message(Integer messageID, String messageText, LocalDateTime timestamp, User sender, User receiver) {
        super();
        this.messageID = messageID;
        this.messageText = messageText;
        this.timestamp = timestamp;
        this.sender = sender;
        this.receiver = receiver;
    }

    public Integer getMessageID() {
        return messageID;
    }

    public void setMessageID(Integer messageID) {
        this.messageID = messageID;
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

    public User getSender() {
        return sender;
    }

    public void setSender(User sender) {
        this.sender = sender;
    }

    public User getReceiver() {
        return receiver;
    }

    public void setReceiver(User receiver) {
        this.receiver = receiver;
    }




}