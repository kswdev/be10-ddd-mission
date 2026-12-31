package com.back.shared.post.event;

public record PostCreatedEvent(
        int postId,
        String title,
        int creatorId,
        String nickname
) {
}
