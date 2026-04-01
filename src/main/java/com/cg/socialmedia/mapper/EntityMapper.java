package com.cg.socialmedia.mapper;

import com.cg.socialmedia.dto.UserDTO;

import com.cg.socialmedia.entity.User;

public class EntityMapper {
    public static UserDTO toUserDTO(User u) {
        return new UserDTO(u.getUserID(), u.getUsername(), u.getEmail(), u.getPosts() != null ? u.getPosts().size() : 0, u.getPosts() != null ? u.getPosts().size() : 0);
    }


}


