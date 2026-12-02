package org.crudfeed.protocol.dto.message;

public record WriteMessageRequestDto (
        String receiverNickname,
        String content
) {}