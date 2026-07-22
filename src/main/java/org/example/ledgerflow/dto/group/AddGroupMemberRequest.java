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
    // 利用 compact constructor 擋下 新增 OWNER 的請求
    public AddGroupMemberRequest {
        if (role == RoleType.OWNER) {
            throw new IllegalArgumentException("不可以透過新增成員 API 指派 OWNER 角色");
        }
    }
}
