package com.cg.socialmedia.services.impl;

import com.cg.socialmedia.DTO.FriendDTO;
import com.cg.socialmedia.entity.Friend;
import com.cg.socialmedia.mapper.EntityMapper;
import com.cg.socialmedia.repository.FriendRepository;
import com.cg.socialmedia.services.FriendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FriendServiceImpl implements FriendService {

    @Autowired
    private FriendRepository friendRepository;

    @Override
    public List<FriendDTO> getFriendsByUserId(int userId) {
        return friendRepository.findAll().stream()
                .filter(friend -> friend.getUser1().getUserId() == userId || friend.getUser2().getUserId() == userId)
                .map(friend -> EntityMapper.toFriendDTO(friend, userId))
                .collect(Collectors.toList());
    }
}
