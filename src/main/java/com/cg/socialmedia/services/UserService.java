package com.cg.socialmedia.services;

import com.cg.socialmedia.DTO.UserDTO;

public interface UserService {
    UserDTO login(String identifier, String password);
    UserDTO getUserById(int userId);
}
