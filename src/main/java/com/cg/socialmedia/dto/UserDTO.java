package com.cg.socialmedia.dto;

public class UserDTO {
    private Integer userID;
    private String username;
    private String email;
    private Integer postCount;
    private Integer friendCount;

    public UserDTO(Integer userID, String username, String email, Integer postCount, Integer friendCount) {
        this.userID = userID;
        this.username = username;
        this.email = email;
        this.postCount = postCount;
        this.friendCount = friendCount;
    }

    public Integer getUserID() {
        return this.userID;
    }

    public void setUserID(Integer userID) {
        this.userID = userID;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getPostCount() {
        return this.postCount;
    }

    public void setPostCount(Integer postCount) {
        this.postCount = postCount;
    }

    public Integer getFriendCount() {
        return this.friendCount;
    }

    public void setFriendCount(Integer friendCount) {
        this.friendCount = friendCount;
    }
}
