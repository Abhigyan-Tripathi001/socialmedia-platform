package com.cg.socialmedia.services;

import com.cg.socialmedia.DTO.UserDTO;
import com.cg.socialmedia.entity.User;
import com.cg.socialmedia.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDTO login(String identifier, String password) {
        Optional<User> userOptional = userRepository.findByEmail(identifier);
        if (!userOptional.isPresent()) {
            userOptional = userRepository.findByUsername(identifier);
        }

        if (userOptional.isPresent()) {
            User user = userOptional.get();
            if (user.getPassword().equals(password)) {
                return convertToDTO(user);
            }
        }
        return null;
    }

    @Override
    public UserDTO getUserById(int userId) {
        User user = userRepository.findById(userId).orElse(null);
        return user != null ? convertToDTO(user) : null;
    }

    private UserDTO convertToDTO(User user) {
        return new UserDTO(
                user.getUserId(),
                user.getUsername(),
                user.getEmail(),
                user.getPassword(),
                user.getProfilePicture()
        );
    }
}
