package org.example.ledgerflow.model;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;

// 2. 定義實體類別
@Entity
@Table(name = "group_member")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GroupMember {
    @EmbeddedId
    private GroupMemberId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("groupId") // 對應 GroupMemberId 中的 groupId
    @JoinColumn(name = "group_id")
    private Group group;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("memberId") // 對應 GroupMemberId 中的 memberId
    @JoinColumn(name = "member_id")
    private Member member;

    @Column(length = 50)
    private String role; // 例如: 'admin', 'editor'
}
