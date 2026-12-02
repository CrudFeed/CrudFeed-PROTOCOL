package org.crudfeed.protocol.dto.account;

import org.crudfeed.protocol.model.Role;

import java.time.Instant;

public record ViewAccountPageDto(
        long id,
        String nickname,
        String displayName,
        String bio,
        Role role,
        long subscribers,
        long subscriptions,
        Instant createdAt,
        Instant lastSeen
) {}