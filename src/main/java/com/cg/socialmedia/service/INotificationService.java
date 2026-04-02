package com.cg.socialmedia.service;

import com.cg.socialmedia.dto.NotificationDTO;
import java.util.List;

public interface INotificationService {

    // 🔥 /users/{userId}/notifications
    List<NotificationDTO> getUserNotifications(Integer userId);
}