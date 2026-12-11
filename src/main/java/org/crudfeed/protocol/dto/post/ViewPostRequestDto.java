package org.crudfeed.protocol.dto.post;

import java.time.Instant;

public record ViewPostRequestDto(
        long id,
        long authorId,
        String authorName,
        Long replyPostId,
        String replyAuthorName,
        String replyContent,
        String content,
        long likes,
        long dislikes,
        Instant createdAt,
        Instant updatedAt
) {}
