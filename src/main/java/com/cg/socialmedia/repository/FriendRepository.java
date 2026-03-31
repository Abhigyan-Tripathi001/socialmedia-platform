package com.cg.socialmedia.repository;

import com.cg.socialmedia.entity.Friend;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FriendRepository extends JpaRepository<Friend, Integer> {
    @Query("SELECT CASE WHEN f.user1.userId = :userId THEN f.user2.userId ELSE f.user1.userId END " +
            "FROM Friend f WHERE f.user1.userId = :userId OR f.user2.userId = :userId")
    List<Integer> findFriendIds(@Param("userId") int userId);
}
