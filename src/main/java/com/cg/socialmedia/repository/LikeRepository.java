package com.cg.socialmedia.repository;

import com.cg.socialmedia.entity.Like;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LikeRepository extends JpaRepository<Like, Integer> {

    //  /users/{userId}/posts/{postId}/likes
    List<Like> findByPost_PostID(Integer postId);
}