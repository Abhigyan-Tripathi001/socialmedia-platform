package com.cg.socialmedia.repository;

import com.cg.socialmedia.entity.Message;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Integer> {

    // /users/{userId}/messages
    List<Message> findBySender_UserIDOrReceiver_UserID(Integer senderId, Integer receiverId);


    @Query("SELECT m FROM Message m WHERE " +
            "(m.sender.userID = :senderId AND m.receiver.userID = :receiverId) OR " +
            "(m.sender.userID = :receiverId AND m.receiver.userID = :senderId)")
    List<Message> getChatBetweenUsers(@Param("senderId") Integer senderId,
                                      @Param("receiverId") Integer receiverId);
}