package com.cg.socialmedia.controller;

import com.cg.socialmedia.dto.AuthRequest;
import com.cg.socialmedia.entity.User;
import com.cg.socialmedia.exception.UserNotFoundException;
import com.cg.socialmedia.repository.UserRepository;
import com.cg.socialmedia.security.JwtUtil;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;

    public AuthController(JwtUtil jwtUtil, UserRepository userRepository) {
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
    }

    //  LOGIN API
//    @PostMapping("/login")
//    public String login(@RequestBody AuthRequest request) {
//
//        //  Check user from DB
//        User user = userRepository.findByUsername(request.getUsername())
//                .orElseThrow(() ->
//                        new UserNotFoundException("Invalid username"));
//
//        //  Check password
//        if (!user.getPassword().equals(request.getPassword())) {
//            throw new RuntimeException("Invalid password");
//        }
//
//        //  Generate JWT Token
//        return jwtUtil.generateToken(user.getUsername(), user.getUserID());
//    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody AuthRequest request) {

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() ->
                        new UserNotFoundException("Invalid username"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return Map.of(
                "token", jwtUtil.generateToken(user.getUsername(), user.getUserID()),
                "userId", user.getUserID()
        );
    }
}