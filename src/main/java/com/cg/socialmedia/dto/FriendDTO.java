package com.cg.socialmedia.dto;

public class FriendDTO {

    private Integer friendshipID;
    private String status;

    private Integer userID;
    private String username;


    public FriendDTO(Integer friendshipID, String status,
                     Integer userID, String username) {
        this.friendshipID = friendshipID;
        this.status = status;
        this.userID = userID;
        this.username = username;
    }

    public Integer getFriendshipID() {
        return friendshipID;
    }

    public void setFriendshipID(Integer friendshipID) {
        this.friendshipID = friendshipID;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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
}