package org.example.ledgerflow.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "records")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Record {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false, length = 255)
    private String title;

    /**
     * ManyToOne = 建立多對一關聯（多個此表的 Record row，指向同一個 Category row）。
     * 在 SQL 資料庫底層，此關係由外鍵（FK）物理維護。
     * <p>
     * fetch = FetchType.LAZY: 啟用懶載入（效能優化防線），不主動 JOIN 撈取 Category 物件，
     * 只有在程式碼中真正呼叫 category 的 getter 時才會觸發 SQL 查詢。
     */
    @ManyToOne(fetch = FetchType.LAZY)
    // JoinColumn = 決定外鍵欄位在當前 records 表中的「欄位名稱」與「約束屬性（如 NOT NULL）」
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id", nullable = false)
    private Group group;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
