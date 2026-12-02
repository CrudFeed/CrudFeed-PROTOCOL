package org.crudfeed.protocol.dto.message;

import java.time.Instant;

public record ViewMessagesResponseDto(
       long id,
       long senderId,
       long receiverId,
       String content,
       Instant createdAt,
       Instant updatedAt
) {}