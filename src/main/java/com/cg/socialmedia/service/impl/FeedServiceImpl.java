package com.cg.socialmedia.service.impl;

import com.cg.socialmedia.dto.FeedDTO;
import com.cg.socialmedia.entity.Post;
import com.cg.socialmedia.mapper.EntityMapper;
import com.cg.socialmedia.repository.PostRepository;
import com.cg.socialmedia.repository.FriendRepository;
import com.cg.socialmedia.service.IFeedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class FeedServiceImpl implements IFeedService {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private FriendRepository friendRepository;

    @Override
    public List<FeedDTO> getFeedByUserId(int userId) {

        List<Integer> friendIds = friendRepository.findFriendIds(userId);

        List<Integer> ids = new java.util.ArrayList<>(friendIds);
        ids.add(userId);

        List<Post> posts = postRepository
                .findByUserUserIDInOrderByTimestampDesc(ids);

        return posts.stream()
                .map(EntityMapper::toFeedDTO)
                .toList();
    }
}