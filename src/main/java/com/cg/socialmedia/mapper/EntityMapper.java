package com.cg.socialmedia.mapper;

import com.cg.socialmedia.dto.NotificationDTO;
import com.cg.socialmedia.entity.Notification;
import com.cg.socialmedia.dto.MessageDTO;
import com.cg.socialmedia.entity.Message;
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
    // MESSAGE
    public static MessageDTO toMessageDTO(Message m) {
        return new MessageDTO(m.getMessageId(), m.getSenderId(), m.getReceiverId(), m.getMessageText(), m.getTimestamp());
    }
}


