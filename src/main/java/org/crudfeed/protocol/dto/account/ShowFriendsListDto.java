package org.crudfeed.protocol.dto.account;

import java.time.Instant;

public record ShowFriendsListDto(
        long friendId,
        String friendName,
        boolean isUserConfirmed,
        boolean isFriendConfirmed,
        Instant lastSeen
) {}