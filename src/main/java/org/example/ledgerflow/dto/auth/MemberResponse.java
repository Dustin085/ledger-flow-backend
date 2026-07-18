package org.example.ledgerflow.dto.auth;

import java.time.LocalDateTime;

public record MemberResponse(
        Integer id,
        String email,
        String avatarUrl,
        String name,
        LocalDateTime createdAt
) {
}
