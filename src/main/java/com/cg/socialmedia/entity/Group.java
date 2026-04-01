package com.cg.socialmedia.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "group_data")
public class Group {

    @Id
    @Column(name = "groupid")
    private Integer groupID;

    @Column(name = "groupName")
    private String groupName;

    @ManyToOne
    @JoinColumn(name = "adminID")
    private User admin;

    public Group() {}

    public Group(Integer groupID, String groupName, User admin) {
        this.groupID = groupID;
        this.groupName = groupName;
        this.admin = admin;
    }

    public Integer getGroupID() {
        return groupID;
    }

    public void setGroupID(Integer groupID) {
        this.groupID = groupID;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public User getAdmin() {
        return admin;
    }

    public void setAdmin(User admin) {
        this.admin = admin;
    }
}