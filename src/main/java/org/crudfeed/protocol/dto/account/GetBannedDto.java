package org.crudfeed.protocol.dto.account;

public record GetBannedDto(
       long userId,
       boolean banned
) {}