package com.cg.socialmedia.services;

import com.cg.socialmedia.dto.NotificationDTO;

import java.util.List;

public interface NotificationService {

    List<NotificationDTO> getNotifications(int userId);
}
