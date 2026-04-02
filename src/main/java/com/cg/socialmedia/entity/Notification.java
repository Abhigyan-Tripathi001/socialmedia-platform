package com.cg.socialmedia.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @Column(name = "notificationID")
    private Integer notificationID;

    private String content;

    private LocalDateTime timestamp;


    @ManyToOne
    @JoinColumn(name = "userID")
    private User user;

    public Notification() {

    }

    public Notification(Integer notificationID, String content, LocalDateTime timestamp, User user) {
        super();
        this.notificationID = notificationID;
        this.content = content;
        this.timestamp = timestamp;
        this.user = user;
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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }



}