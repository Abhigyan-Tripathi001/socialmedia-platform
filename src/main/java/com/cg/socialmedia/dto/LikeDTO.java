package com.cg.socialmedia.dto;

import java.time.LocalDateTime;

public class LikeDTO {

    private Integer likeID;
    private LocalDateTime timestamp;

    private Integer userID;
    private String username;

    private Integer postID;

    private String userEmail;

    public LikeDTO(Integer likeID, LocalDateTime timestamp,
                   Integer userID, String username,
                   Integer postID, String userEmail) {
        this.likeID = likeID;
        this.timestamp = timestamp;
        this.userID = userID;
        this.username = username;
        this.postID = postID;
        this.userEmail = userEmail;
    }

    public Integer getLikeID() {
        return likeID;
    }

    public void setLikeID(Integer likeID) {
        this.likeID = likeID;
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

    public Integer getPostID() {
        return postID;
    }

    public void setPostID(Integer postID) {
        this.postID = postID;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }


}