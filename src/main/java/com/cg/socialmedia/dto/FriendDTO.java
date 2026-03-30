package com.cg.socialmedia.dto;

public class FriendDTO {
    private int userId;
    private String username;
    private String status;

    public FriendDTO() {
    }

    public FriendDTO(int userId, String username, String status) {
        this.userId = userId;
        this.username = username;
        this.status = status;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
