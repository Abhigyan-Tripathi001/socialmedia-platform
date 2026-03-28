package com.cg.socialmedia.controller;

import com.cg.socialmedia.DTO.FriendDTO;
import com.cg.socialmedia.services.FriendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/friends")
public class FriendController {

    @Autowired
    private FriendService friendService;

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<FriendDTO>> getFriendsByUserId(@PathVariable("userId") int userId) {
        List<FriendDTO> friends = friendService.getFriendsByUserId(userId);
        return new ResponseEntity<>(friends, HttpStatus.OK);
    }
}
