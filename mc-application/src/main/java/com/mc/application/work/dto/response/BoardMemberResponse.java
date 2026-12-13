package com.mc.application.work.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BoardMemberResponse {
    private UUID userId;
    private String fullName;
    private String email;
    private String avatarUrl;
    private Long roleId;
    private LocalDateTime joinedAt;
}
