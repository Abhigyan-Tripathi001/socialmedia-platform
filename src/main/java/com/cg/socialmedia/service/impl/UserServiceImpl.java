package com.cg.socialmedia.service.impl;

import com.cg.socialmedia.dto.UserDTO;
import com.cg.socialmedia.entity.User;
import com.cg.socialmedia.exception.UserNotFoundException;
import com.cg.socialmedia.mapper.EntityMapper;
import com.cg.socialmedia.repository.UserRepository;
import com.cg.socialmedia.service.IUserService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements IUserService {
    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserDTO> getAllUsers() {
        return this.userRepository.findAll().stream().map(EntityMapper::toUserDTO).toList();
    }

    public UserDTO getUserById(Integer userId) {
        User user = (User)this.userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User not found with id: " + String.valueOf(userId)));
        return EntityMapper.toUserDTO(user);
    }
}
