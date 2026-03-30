package com.cg.socialmedia.mapper;

import com.cg.socialmedia.dto.GroupDTO;
import com.cg.socialmedia.dto.NotificationDTO;
import com.cg.socialmedia.entity.GroupEntity;
import com.cg.socialmedia.entity.Notification;
import com.cg.socialmedia.dto.MessageDTO;
import com.cg.socialmedia.entity.Message;
import com.cg.socialmedia.DTO.FriendDTO;
import com.cg.socialmedia.entity.Friend;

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

    public static FriendDTO toFriendDTO(Friend friend, int userId) {
        if (friend == null) return null;
        if (friend.getUser1().getUserId() == userId) {
            return new FriendDTO(friend.getUser2().getUserId(), friend.getUser2().getUsername(), friend.getStatus());
        } else {
            return new FriendDTO(friend.getUser1().getUserId(), friend.getUser1().getUsername(), friend.getStatus());
        }
    }

    public static GroupDTO toGroupDTO(GroupEntity g) {
        if (g == null) return null;
        return new GroupDTO(g.getGroupId(),
                g.getGroupName(),
                g.getAdminId(),
                g.getAdmin() != null ? g.getAdmin().getUsername() : null,
                g.getAdmin() != null ? g.getAdmin().getEmail() : null
        );
    }
}


