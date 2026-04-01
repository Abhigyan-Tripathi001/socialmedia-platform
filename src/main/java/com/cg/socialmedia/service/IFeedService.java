package com.cg.socialmedia.service;

import com.cg.socialmedia.dto.FeedDTO;

import java.util.List;

public interface IFeedService {

    List<FeedDTO> getFeedByUserId(int userId);
}
