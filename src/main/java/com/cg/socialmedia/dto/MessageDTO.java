package com.cg.socialmedia.dto;

import java.time.LocalDateTime;

public class MessageDTO {

    private Integer messageID;
    private String messageText;
    private LocalDateTime timestamp;

    private Integer senderID;
    private String senderName;

    private Integer receiverID;
    private String receiverName;


    private Boolean isRead;

    public MessageDTO(Integer messageID, String messageText, LocalDateTime timestamp,
                      Integer senderID, String senderName,
                      Integer receiverID, String receiverName,
                      Boolean isRead) {
        this.messageID = messageID;
        this.messageText = messageText;
        this.timestamp = timestamp;
        this.senderID = senderID;
        this.senderName = senderName;
        this.receiverID = receiverID;
        this.receiverName = receiverName;
        this.isRead = isRead;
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

    public Integer getSenderID() {
        return senderID;
    }

    public void setSenderID(Integer senderID) {
        this.senderID = senderID;
    }

    public String getSenderName() {
        return senderName;
    }

    public void setSenderName(String senderName) {
        this.senderName = senderName;
    }

    public Integer getReceiverID() {
        return receiverID;
    }

    public void setReceiverID(Integer receiverID) {
        this.receiverID = receiverID;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public Boolean getIsRead() {
        return isRead;
    }

    public void setIsRead(Boolean isRead) {
        this.isRead = isRead;
    }




}