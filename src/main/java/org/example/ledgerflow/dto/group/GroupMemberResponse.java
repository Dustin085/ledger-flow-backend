package org.example.ledgerflow.dto.group;

import org.example.ledgerflow.model.RoleType;

import java.time.LocalDateTime;

public record GroupMemberResponse(
        Long id,
        Integer groupId,
        String groupName,
        Integer memberId,
        String memberName,
        String memberEmail,
        RoleType role,
        LocalDateTime joinAt
) {
}
