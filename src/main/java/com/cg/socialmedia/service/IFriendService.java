package com.cg.socialmedia.service;

import com.cg.socialmedia.dto.FriendDTO;
import java.util.List;

public interface IFriendService {

    //  /users/{userId}/friends
    List<FriendDTO> getUserFriends(Integer userId);
}