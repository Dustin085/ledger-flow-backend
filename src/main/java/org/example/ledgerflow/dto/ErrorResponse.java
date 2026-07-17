package org.example.ledgerflow.dto;

// record 會自動幫你生成：
// 1. private final String error 屬性
// 2. 建構子 ErrorResponse(String error)
// 3. getter 方法: error() (注意：record 的 getter 不帶 get 前綴)
// 4. equals(), hashCode(), toString()
public record ErrorResponse(String error) {
}
