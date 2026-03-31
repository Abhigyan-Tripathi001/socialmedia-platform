package com.cg.socialmedia.dto;

import java.time.LocalDateTime;

public class TrendingDTO {

    private int postId;
    private String content;
    private LocalDateTime timestamp;

    private int userId;
    private String username;
    private String email;

    private long likes;
    private long comments;
    private long score;

    public TrendingDTO(int postId, String content, LocalDateTime timestamp,
                           int userId, String username, String email,
                           long likes, long comments) {
        this.postId = postId;
        this.content = content;
        this.timestamp = timestamp;
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.likes = likes;
        this.comments = comments;
        this.score = likes + comments;
    }

    public int getPostId() { return postId; }
    public String getContent() { return content; }
    public LocalDateTime getTimestamp() { return timestamp; }

    public int getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }

    public long getLikes() { return likes; }
    public long getComments() { return comments; }
}