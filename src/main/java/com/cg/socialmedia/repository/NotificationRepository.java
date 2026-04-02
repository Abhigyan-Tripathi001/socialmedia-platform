package com.cg.socialmedia.repository;

import com.cg.socialmedia.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Integer> {

    // /users/{userId}/notifications
    List<Notification> findByUser_UserID(Integer userId);
}