package org.example.ledgerflow.dto.record;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record RecordResponse(
        Long id,
        BigDecimal amount,
        String title,

        // 分類資訊
        Integer categoryId,
        String categoryName, // 直接回傳 分類名稱 讓前端不需要再抓一次資料

        // 前端正常使用時通常會先透過 group/{id} 取得群組名稱，故不再回傳 groupName
        Integer groupId,

        // 建立者資訊
        Integer createdById,
        String createdByName,

        //️ 修改者資訊
        Integer updatedById,
        String updatedByName,

        LocalDate recordDate,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
