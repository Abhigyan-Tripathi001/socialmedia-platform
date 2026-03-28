package com.cg.socialmedia.repository;

import com.cg.socialmedia.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<Message, Integer> {
}
