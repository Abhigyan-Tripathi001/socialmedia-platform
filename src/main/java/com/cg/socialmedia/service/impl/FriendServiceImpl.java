package com.cg.socialmedia.service.impl;

import com.cg.socialmedia.dto.FriendDTO;
import com.cg.socialmedia.entity.Friend;
import com.cg.socialmedia.exception.FriendNotFoundException;
import com.cg.socialmedia.mapper.EntityMapper;
import com.cg.socialmedia.repository.FriendRepository;
import com.cg.socialmedia.service.IFriendService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FriendServiceImpl implements IFriendService {

    private final FriendRepository friendRepository;

    public FriendServiceImpl(FriendRepository friendRepository) {
        this.friendRepository = friendRepository;
    }

    // /users/{userId}/friends
    @Override
    public List<FriendDTO> getUserFriends(Integer userId) {

        List<Friend> friends =
                friendRepository.findByUser1_UserIDOrUser2_UserID(userId, userId);

        if (friends.isEmpty()) {
            throw new FriendNotFoundException(
                    "No friends found for user id: " + userId);
        }

        return friends.stream()
                .map(f -> EntityMapper.toFriendDTO(f, userId))
                .toList();
    }
}