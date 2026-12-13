package com.mc.application.work.dto.external;

public record ExternalUserDto(
    String id,
    String fullName,
    String email,
    String avatarUrl
) { }
