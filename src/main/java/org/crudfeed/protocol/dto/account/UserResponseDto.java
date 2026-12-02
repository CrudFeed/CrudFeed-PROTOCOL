package org.crudfeed.protocol.dto.account;

import org.crudfeed.protocol.model.Role;

public record UserResponseDto(
        long id,
        String email,
        String nickname,
        String displayName,
        Role role
) {}