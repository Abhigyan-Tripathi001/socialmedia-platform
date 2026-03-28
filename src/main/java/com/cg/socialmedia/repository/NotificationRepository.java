package com.cg.socialmedia.repository;

import com.cg.socialmedia.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Integer> {
}
