package com.cg.socialmedia.repository;

import com.cg.socialmedia.entity.Friend;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FriendRepository extends JpaRepository<Friend, Integer> {

    // /users/{userId}/friends
    List<Friend> findByUser1_UserIDOrUser2_UserID(Integer userId1, Integer userId2);
}