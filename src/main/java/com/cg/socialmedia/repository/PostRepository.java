package com.cg.socialmedia.repository;

import com.cg.socialmedia.entity.Post;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Integer> {

    //  /users/{userId}/posts
    List<Post> findByUser_UserID(Integer userId);

    // /users/{userId}/posts/{postId}
    Post findByPostIDAndUser_UserID(Integer postId, Integer userId);

    List<Post> findByUserUserIDInOrderByTimestampDesc(List<Integer> userIds);
    
}