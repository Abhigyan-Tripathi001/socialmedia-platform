package com.cg.socialmedia.repository;

import com.cg.socialmedia.entity.Friend;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FriendRepository extends JpaRepository<Friend, Integer> {

    // /users/{userId}/friends
    List<Friend> findByUser1_UserIDOrUser2_UserID(Integer userId1, Integer userId2);

    @Query("SELECT CASE WHEN f.user1.userID = :userId THEN f.user2.userID ELSE f.user1.userID END " +
            "FROM Friend f WHERE f.user1.userID = :userId OR f.user2.userID = :userId")
    List<Integer> findFriendIds(@Param("userId") int userId);

}