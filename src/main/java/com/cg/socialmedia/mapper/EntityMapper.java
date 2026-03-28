package com.cg.socialmedia.mapper;

import com.cg.socialmedia.dto.NotificationDTO;
import com.cg.socialmedia.entity.Notification;

public class EntityMapper {

    public static NotificationDTO toNotificationDTO(Notification n) {
        if(n==null) return null;
        return new NotificationDTO(
                n.getNotificationId(),
                n.getUser().getUserId(),
                n.getUser().getUsername(),
                n.getContent(),
                n.getTimestamp()
        );
    }

}
