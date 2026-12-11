package org.crudfeed.protocol.dto.post;

public record PostReplyRequestDto(
        long postId,
        String content
) {}