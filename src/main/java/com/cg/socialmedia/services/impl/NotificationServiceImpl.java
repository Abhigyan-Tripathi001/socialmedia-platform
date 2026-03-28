package com.cg.socialmedia.services.impl;


import com.cg.socialmedia.dto.NotificationDTO;
import com.cg.socialmedia.entity.Notification;
import com.cg.socialmedia.mapper.EntityMapper;
import com.cg.socialmedia.repository.NotificationRepository;
import com.cg.socialmedia.services.NotificationService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationServiceImpl implements NotificationService {
    private final NotificationRepository repo;

    public NotificationServiceImpl(NotificationRepository repo) {
        this.repo = repo;
    }

    //	@Override
//	public List<NotificationDTO> getNotifications(int userId) {
//	    return repo.findByUserId(userId)
//	            .stream()
//	            .map(EntityMapper::toNotificationDTO)
//	            .toList();
//	}
    @Override
    public List<NotificationDTO> getNotifications(int userId) {

        List<Notification> list = repo.findByUser_userId(userId);


        return list.stream()
                .map(EntityMapper::toNotificationDTO)
                .toList();
    }
}


