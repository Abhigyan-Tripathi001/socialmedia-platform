package com.cg.socialmedia.repository;

import com.cg.socialmedia.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Integer> {
    List<Message> findBySenderId(int senderId);
}
