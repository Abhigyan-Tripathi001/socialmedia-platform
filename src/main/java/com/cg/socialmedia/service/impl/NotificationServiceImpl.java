package com.cg.socialmedia.service.impl;

import com.cg.socialmedia.dto.NotificationDTO;
import com.cg.socialmedia.entity.Notification;
import com.cg.socialmedia.exception.NotificationNotFoundException;
import com.cg.socialmedia.mapper.EntityMapper;
import com.cg.socialmedia.repository.NotificationRepository;
import com.cg.socialmedia.service.INotificationService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationServiceImpl implements INotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationServiceImpl(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    // /users/{userId}/notifications
    @Override
    public List<NotificationDTO> getUserNotifications(Integer userId) {

        List<Notification> notifications =
                notificationRepository.findByUser_UserID(userId);

        if (notifications.isEmpty()) {
            throw new NotificationNotFoundException(
                    "No notifications found for user id: " + userId);
        }

        return notifications.stream()
                .map(EntityMapper::toNotificationDTO)
                .toList();
    }
}