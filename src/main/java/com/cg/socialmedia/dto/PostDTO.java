package com.cg.socialmedia.dto;

import java.time.LocalDateTime;

public class PostDTO {

    private int postId;
    private String content;
    private LocalDateTime timestamp;

    private int userId;
    private String username;
    private String email;

    public PostDTO(int postId, String content, LocalDateTime timestamp,
                   int userId, String username, String email) {
        this.postId = postId;
        this.content = content;
        this.timestamp = timestamp;
        this.userId = userId;
        this.username = username;
        this.email = email;
    }

    public int getPostId() {
        return postId;
    }

    public String getContent() {
        return content;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }
}