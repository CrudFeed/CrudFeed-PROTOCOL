package org.crudfeed.protocol.dto.mod;

public record ModActionRoleResultResponseDto(
        boolean ok,
        String text,
        ModRoleInfoResponseDto mod
)
{}