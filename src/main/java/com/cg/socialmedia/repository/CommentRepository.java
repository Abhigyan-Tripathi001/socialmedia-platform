package com.cg.socialmedia.repository;

import com.cg.socialmedia.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Integer> {

    // /users/{userId}/posts/{postId}
    List<Comment> findByPost_PostID(Integer postId);
}