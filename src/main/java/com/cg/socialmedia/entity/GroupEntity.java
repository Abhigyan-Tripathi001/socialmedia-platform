package com.cg.socialmedia.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "group_data")
public class GroupEntity {

    @Id
    @Column(name = "groupID", nullable = false)
    private int groupId;

    @NotNull
    @Column(name = "groupName", nullable = false, length = 255)
    private String groupName;

    @Column(name = "adminID", nullable = false)
    private int adminId;

    @ManyToOne
    @JoinColumn(name = "adminID", referencedColumnName = "userID", insertable = false, updatable = false)
    private User admin;


    public GroupEntity() {}

    public GroupEntity(int groupId, String groupName, int adminId) {
        this.groupId = groupId;
        this.groupName = groupName;
        this.adminId = adminId;
    }



    public int getGroupId() {
        return groupId;
    }

    public void setGroupId(int groupId) {
        this.groupId = groupId;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public int getAdminId() {
        return adminId;
    }

    public void setAdminId(int adminId) {
        this.adminId = adminId;
    }


    public User getAdmin() {
        return admin;
    }
}

