package org.crudfeed.protocol.dto.message;

public record EditMessageRequestDto (
        long messageId,
        String content
) {}