package com.cg.socialmedia.mapper;

import com.cg.socialmedia.dto.*;
import com.cg.socialmedia.entity.*;

public class EntityMapper {

    public static UserDTO toUserDTO(User u) {
        return new UserDTO(u.getUserID(), u.getUsername(), u.getEmail(), u.getPosts() != null ? u.getPosts().size() : 0, u.getPosts() != null ? u.getPosts().size() : 0);
    }


    public static PostDTO toPostDTO(Post p) {
        return new PostDTO(
                p.getPostID(),
                p.getContent(),
                p.getTimestamp(),
                p.getUser().getUserID(),
                p.getUser().getUsername(),
                p.getLikes() != null ? p.getLikes().size() : 0,
                p.getComments() != null ? p.getComments().size() : 0
        );
    }

    public static CommentDTO toCommentDTO(Comment c) {
        return new CommentDTO(
                c.getCommentID(),
                c.getCommentText(),
                c.getTimestamp(),
                c.getUser().getUserID(),
                c.getUser().getUsername(),
                c.getPost().getPostID(),
                0
        );
    }

    public static LikeDTO toLikeDTO(Like l) {
        return new LikeDTO(
                l.getLikeID(),
                l.getTimestamp(),
                l.getUser().getUserID(),
                l.getUser().getUsername(),
                l.getPost().getPostID(),
                l.getUser().getEmail() // extra field
        );
    }

    public static GroupDTO toGroupDTO(Group g) {
        return new GroupDTO(
                g.getGroupID(),
                g.getGroupName(),
                g.getAdmin().getUserID(),
                g.getAdmin().getUsername(),
                0,              // memberCount (not in DB)
                "N/A"           // groupDescription (not in DB)
        );
    }

    public static NotificationDTO toNotificationDTO(Notification n) {
        return new NotificationDTO(
                n.getNotificationID(),
                n.getContent(),
                n.getTimestamp(),
                n.getUser().getUserID(),
                n.getUser().getUsername(),
                false
        );
    }

    public static FriendDTO toFriendDTO(Friend f, Integer currentUserId) {
        User friend = f.getUser1().getUserID().equals(currentUserId) ? f.getUser2() : f.getUser1();
        return new FriendDTO(
                f.getFriendshipID(),
                f.getStatus(),
                friend.getUserID(),
                friend.getUsername()
        );
    }
    public static MessageDTO toMessageDTO(Message m) {
        return new MessageDTO(
                m.getMessageID(),
                m.getMessageText(),
                m.getTimestamp(),
                m.getSender().getUserID(),
                m.getSender().getUsername(),
                m.getReceiver().getUserID(),
                m.getReceiver().getUsername(),
                false
        );
    }

    public static FeedDTO toFeedDTO(Post post) {
        if (post == null) return null;

        String content = post.getContent() != null ? post.getContent() : "";

        String[] words = content.trim().split("\\s+");
        String preview = "";

        if (words.length >= 2) {
            preview = words[0] + " " + words[1];
        } else if (words.length == 1) {
            preview = words[0];
        }

        return new FeedDTO(
                post.getUser().getUsername(),
                preview,
                post.getTimestamp(),
                post.getPostID(),
                post.getUser().getUserID()

        );
    }
    public static TrendingDTO toTrendingDTO(Post p) {
        return new TrendingDTO(
                p.getPostID(),
                p.getContent(),
                p.getTimestamp(),
                p.getUser().getUserID(),
                p.getUser().getUsername(),
                p.getUser().getEmail(),
                p.getLikes() != null ? p.getLikes().size() : 0,
                p.getComments() != null ? p.getComments().size() : 0
        );
    }


}


