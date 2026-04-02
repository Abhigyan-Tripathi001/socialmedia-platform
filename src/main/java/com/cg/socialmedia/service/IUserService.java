package com.cg.socialmedia.service;

import com.cg.socialmedia.dto.UserDTO;
import java.util.List;

public interface IUserService {
    List<UserDTO> getAllUsers();

    UserDTO getUserById(Integer userId);
}
