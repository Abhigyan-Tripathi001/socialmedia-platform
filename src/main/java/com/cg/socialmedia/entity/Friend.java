package com.cg.socialmedia.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "friends")
public class Friend {
    @Id
    @Column(name = "friendshipID")
    private int friendshipId;

    @Column(name = "status", nullable = false)
    private String status;

    @ManyToOne
    @JoinColumn(name = "userID1", referencedColumnName = "userID")
    private User user1;

    @ManyToOne
    @JoinColumn(name = "userID2", referencedColumnName = "userID")
    private User user2;

    public Friend() {

    }

    public Friend(int friendshipId, User user1, User user2, String status) {
        this.friendshipId = friendshipId;
        this.user1 = user1;
        this.user2 = user2;
        this.status = status;
    }

    public int getFriendshipId() {
        return friendshipId;
    }

    public void setFriendshipId(int friendshipId) {
        this.friendshipId = friendshipId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public User getUser1() {
        return user1;
    }

    public void setUser1(User user1) {
        this.user1 = user1;
    }

    public User getUser2() {
        return user2;
    }

    public void setUser2(User user2) {
        this.user2 = user2;
    }
}

