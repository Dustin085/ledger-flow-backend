package org.example.ledgerflow.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

// 2. 定義實體類別
@Entity
@Table(
        name = "group_member",
        // 宣告聯合唯一約束，同一群組不會有重複的人，同一人不能重複加入同一群組。
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uc_member_group",
                        columnNames = {"member_id", "group_id"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GroupMember {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id", nullable = false)
    private Group group;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    // OWNER 是群組建立者，擁有最高權限，可以轉讓，一個群組最多只能有一個 OWNER
    // ADMIN 是群組管理者，可以修改群組資訊，新增/踢出 成員，修改記帳明細(record)
    // EDITOR 是群組可修改者，可以修改記帳明細
    // READER 是群組唯讀者，不可修改任何群組內容或記帳明細
    // @Enumerated(EnumType.STRING) 會用 VARCHAR 的方式存在資料表內，預設是 EnumType.ORDINAL (enum 序數)
    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false, length = 20)
    private RoleType role; // 'OWNER", 'ADMIN', 'EDITOR', 'READER'

    @CreationTimestamp
    @Column(name = "joined_at", updatable = false)
    private LocalDateTime joinedAt;


    /* 通用方法 */
    // 回傳一個群組成員是否可以修改 record
    public boolean canEditRecord() {
        return this.role != RoleType.READER;
    }

    // 回傳一個群組成員是否可以修改群組內容、新增/踢出 成員
    public boolean canEditGroup() {
        return this.role == RoleType.OWNER || this.role == RoleType.ADMIN;
    }

    // 回傳一個群組成員是否是 OWNER
    public boolean isOwner() {
        return this.role == RoleType.ADMIN;
    }
}
