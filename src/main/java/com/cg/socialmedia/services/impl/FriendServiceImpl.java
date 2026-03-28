package com.cg.socialmedia.services;

import com.cg.socialmedia.DTO.FriendDTO;
import com.cg.socialmedia.entity.Friend;
import com.cg.socialmedia.mapper.FriendMapper;
import com.cg.socialmedia.repository.FriendRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FriendServiceImpl implements FriendService {

    @Autowired
    private FriendRepository friendRepository;

    @Autowired
    private FriendMapper friendMapper;

    @Override
    public List<FriendDTO> getFriendsByUserId(int userId) {
        return friendRepository.findAll().stream()
                .filter(friend -> friend.getUserId1() == userId || friend.getUserId2() == userId)
                .map(friend -> friendMapper.toDTO(friend, userId))
                .collect(Collectors.toList());
    }
}
