package com.cg.socialmedia.dto;

import java.time.LocalDateTime;

public class NotificationDTO {

    private Integer notificationID;
    private String content;
    private LocalDateTime timestamp;

    private Integer userID;
    private String username;


    private Boolean isRead;

    public NotificationDTO(Integer notificationID, String content, LocalDateTime timestamp,
                           Integer userID, String username,
                           Boolean isRead) {
        this.notificationID = notificationID;
        this.content = content;
        this.timestamp = timestamp;
        this.userID = userID;
        this.username = username;
        this.isRead = isRead;
    }

    public Integer getNotificationID() {
        return notificationID;
    }

    public void setNotificationID(Integer notificationID) {
        this.notificationID = notificationID;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Integer getUserID() {
        return userID;
    }

    public void setUserID(Integer userID) {
        this.userID = userID;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Boolean getIsRead() {
        return isRead;
    }

    public void setIsRead(Boolean isRead) {
        this.isRead = isRead;
    }


}