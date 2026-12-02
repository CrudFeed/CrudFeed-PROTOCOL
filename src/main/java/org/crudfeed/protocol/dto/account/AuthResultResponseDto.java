package org.crudfeed.protocol.dto.account;

public record AuthResultResponseDto(
        boolean ok,
        String error,
        UserResponseDto user
) {}