package org.example.ledgerflow.dto.record;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

// DTO: 限定前端建立 record 時提交的資料格式
public record CreateRecordRequest(
        @NotNull(message = "必須指定所屬群組")
        Integer groupId,

        @NotNull(message = "金額不能為空")
        // 金額可為 0
        BigDecimal amount,

        @NotBlank(message = "記帳標題不能為空")
        @Size(max = 255, message = "標題長度不能超過 255 字元")
        String title,

        @NotNull(message = "必須指定分類")
        Integer categoryId
) {
}
