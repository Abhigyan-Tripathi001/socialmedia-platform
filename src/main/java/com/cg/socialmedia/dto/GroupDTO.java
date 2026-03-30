package com.cg.socialmedia.dto;

public class GroupDTO {

    private int groupId;
    private String groupName;
    private int adminId;
    private String adminUsername;
    private String adminEmail;

    public GroupDTO() {}

    public GroupDTO(int groupId, String groupName, int adminId,String adminUsername, String adminEmail) {
        this.groupId = groupId;
        this.groupName = groupName;
        this.adminId = adminId;
        this.adminUsername = adminUsername;
        this.adminEmail = adminEmail;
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

    public String getAdminUsername() {
        return adminUsername;
    }

    public String getAdminEmail() {
        return adminEmail;
    }


}