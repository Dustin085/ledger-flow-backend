package org.example.ledgerflow.dto.record;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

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
        Integer categoryId,

        @NotNull(message = "必須指定紀錄時間")
        LocalDate recordDate

        // auth guard 完成之前先直接傳入
//        @NotNull(message = "auth guard 完成之前請直接填入建立者 id")
//        Integer createdById
) {
}
