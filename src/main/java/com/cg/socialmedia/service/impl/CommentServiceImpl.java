package com.cg.socialmedia.service.impl;

import com.cg.socialmedia.dto.CommentDTO;
import com.cg.socialmedia.entity.Comment;
import com.cg.socialmedia.exception.CommentNotFoundException;
import com.cg.socialmedia.mapper.EntityMapper;
import com.cg.socialmedia.repository.CommentRepository;
import com.cg.socialmedia.service.ICommentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl implements ICommentService {

    private final CommentRepository commentRepository;

    public CommentServiceImpl(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    // /users/{userId}/posts/{postId}
    @Override
    public List<CommentDTO> getCommentsOfPost(Integer userId, Integer postId) {
    	
    	List<Comment> comments = commentRepository.findByPost_PostID(postId);

    	if (comments.isEmpty()) {
    	    throw new CommentNotFoundException(
    	            "No comments found for post id: " + postId);
    	}

    	return comments.stream()
    	        .map(EntityMapper::toCommentDTO)
    	        .toList();

//        List<Comment> comments = commentRepository.findByPost_PostID(postId);
//
//        return comments.stream()
//                .map(EntityMapper::toCommentDTO)
//                .toList();
    }
}