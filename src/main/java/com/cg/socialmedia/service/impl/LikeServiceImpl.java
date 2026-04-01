package com.cg.socialmedia.service.impl;

import com.cg.socialmedia.dto.LikeDTO;
import com.cg.socialmedia.entity.Like;
import com.cg.socialmedia.exception.LikeNotFoundException;
import com.cg.socialmedia.mapper.EntityMapper;
import com.cg.socialmedia.repository.LikeRepository;
import com.cg.socialmedia.service.ILikeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LikeServiceImpl implements ILikeService {

    private final LikeRepository likeRepository;

    public LikeServiceImpl(LikeRepository likeRepository) {
        this.likeRepository = likeRepository;
    }

    // 🔥 /users/{userId}/posts/{postId}/likes
    @Override
    public List<LikeDTO> getLikesOfPost(Integer userId, Integer postId) {

        List<Like> likes = likeRepository.findByPost_PostID(postId);

        if (likes.isEmpty()) {
            throw new LikeNotFoundException(
                    "No likes found for post id: " + postId);
        }

        return likes.stream()
                .map(EntityMapper::toLikeDTO)
                .toList();
    }
}