package com.cg.socialmedia.dto;
import java.time.LocalDateTime;
public class FeedDTO {


    private String username;
    private String contentPreview;
    private LocalDateTime timestamp;
    private final int postID;
    private int userID;

    public int getUserID() {
        return userID;
    }

    public FeedDTO(String username, String contentPreview, LocalDateTime timestamp, int postID, int userID) {
        this.username = username;
        this.contentPreview = contentPreview;
        this.timestamp = timestamp;
        this.postID = postID;
        this.userID = userID;
    }

    // getters & setters
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getContentPreview() {
        return contentPreview;
    }

    public void setContentPreview(String contentPreview) {
        this.contentPreview = contentPreview;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public int getPostID() {return postID;}
}

