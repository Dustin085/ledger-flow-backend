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

    @Column(length = 50)
    private String role; // 例如: 'admin', 'editor'

    @CreationTimestamp
    @Column(name = "joined_at", updatable = false)
    private LocalDateTime joinedAt;
}
