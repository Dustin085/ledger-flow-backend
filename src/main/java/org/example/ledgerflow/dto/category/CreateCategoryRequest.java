package org.example.ledgerflow.dto.category;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.example.ledgerflow.model.TransactionType;

public record CreateCategoryRequest(
        @NotNull(message = "分類必須有名稱")
        @Size(max = 255, message = "名稱最多 255 個字元")
        String name,

        @NotNull(message = "必須分類是收入(income)或支出(expense)")
        TransactionType type
) {
}
