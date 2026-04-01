package com.cg.socialmedia.dto;

public class FriendDTO {

    private Integer friendshipID;
    private String status;

    private Integer user1ID;
    private String user1Name;

    private Integer user2ID;
    private String user2Name;

    private String since; // friendship time

    public FriendDTO(Integer friendshipID, String status,
                     Integer user1ID, String user1Name,
                     Integer user2ID, String user2Name,
                     String since) {
        this.friendshipID = friendshipID;
        this.status = status;
        this.user1ID = user1ID;
        this.user1Name = user1Name;
        this.user2ID = user2ID;
        this.user2Name = user2Name;
        this.since = since;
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

    public Integer getUser1ID() {
        return user1ID;
    }

    public void setUser1ID(Integer user1id) {
        user1ID = user1id;
    }

    public String getUser1Name() {
        return user1Name;
    }

    public void setUser1Name(String user1Name) {
        this.user1Name = user1Name;
    }

    public Integer getUser2ID() {
        return user2ID;
    }

    public void setUser2ID(Integer user2id) {
        user2ID = user2id;
    }

    public String getUser2Name() {
        return user2Name;
    }

    public void setUser2Name(String user2Name) {
        this.user2Name = user2Name;
    }

    public String getSince() {
        return since;
    }

    public void setSince(String since) {
        this.since = since;
    }

}