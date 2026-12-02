package org.crudfeed.protocol.dto.post;

public record EditPostRequestDto (
        long postId,
        String content
) {}