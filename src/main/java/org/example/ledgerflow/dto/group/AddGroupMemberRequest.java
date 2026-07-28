package org.example.ledgerflow.dto.group;

import jakarta.validation.constraints.NotNull;
import org.example.ledgerflow.model.RoleType;

public record AddGroupMemberRequest(
        @NotNull(message = "群組 ID 不能為空")
        Integer groupId,

        @NotNull(message = "成員 ID 不能為空")
        Integer memberId,

        @NotNull(message = "角色種類不能為空")
        RoleType role
) {
}
