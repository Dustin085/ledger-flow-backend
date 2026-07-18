package org.example.ledgerflow.dto.record;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record RecordResponse(
        Long id,
        BigDecimal amount,
        String title,
        Integer categoryId,
        String categoryName, // 直接回傳 分類名稱 讓前端不需要再抓一次資料
        Integer groupId,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
