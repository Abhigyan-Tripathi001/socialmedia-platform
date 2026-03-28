package com.cg.socialmedia.repository;

import com.cg.socialmedia.entity.Friend;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FriendRepository extends JpaRepository<Friend, Integer> {
}
