package com.cg.socialmedia.services;

import com.cg.socialmedia.dto.FeedDTO;

import java.util.List;

public interface FeedService {

    List<FeedDTO> getFeedByUserId(int userId);
}
