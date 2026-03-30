package com.cg.socialmedia.services;

import com.cg.socialmedia.dto.FriendDTO;
import java.util.List;

public interface FriendService {
    List<FriendDTO> getFriendsByUserId(int userId);
}
