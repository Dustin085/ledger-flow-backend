package org.example.ledgerflow.dto.category;

import org.example.ledgerflow.model.TransactionType;

public record CategoryResponse(
        Integer id,
        String name,
        TransactionType type
) {
}
