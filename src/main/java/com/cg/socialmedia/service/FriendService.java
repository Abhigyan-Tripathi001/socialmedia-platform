package com.cg.socialmedia.service;

import com.cg.socialmedia.dto.FriendDTO;
import java.util.List;

public interface FriendService {
    List<FriendDTO> getFriendsByUserId(int userId);
}
