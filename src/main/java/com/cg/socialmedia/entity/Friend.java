package com.cg.socialmedia.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "friends")
public class Friend {
    @Id
    @Column(name = "friendshipID")
    private int friendshipId;

    @Column(name = "userID1", nullable = false)
    private int userId1;

    @Column(name = "userID2", nullable = false)
    private int userId2;

    @Column(name = "status", nullable = false)
    private String status;

    @ManyToOne
    @JoinColumn(name = "userID1", referencedColumnName = "userID", insertable = false, updatable = false)
    private User user1;

    @ManyToOne
    @JoinColumn(name = "userID2", referencedColumnName = "userID", insertable = false, updatable = false)
    private User user2;

    public Friend() {

    }

    public Friend(int friendshipId, int userId1, int userId2, String status) {
        this.friendshipId = friendshipId;
        this.userId1 = userId1;
        this.userId2 = userId2;
        this.status = status;
    }

    public int getFriendshipId() {
        return friendshipId;
    }

    public void setFriendshipId(int friendshipId) {
        this.friendshipId = friendshipId;
    }

    public int getUserId1() {
        return userId1;
    }

    public void setUserId1(int userId1) {
        this.userId1 = userId1;
    }

    public int getUserId2() {
        return userId2;
    }

    public void setUserId2(int userId2) {
        this.userId2 = userId2;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

