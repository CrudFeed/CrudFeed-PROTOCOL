package org.crudfeed.protocol.dto.account;

public record DeleteAccountRequestDto(
        String email,
        String nickname
)
{}