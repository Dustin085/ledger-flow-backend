package org.example.ledgerflow.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

// 1. 定義複合主鍵類別
@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class GroupMemberId implements Serializable {
    @Column(name = "group_id")
    private Integer groupId;

    @Column(name = "member_id")
    private Integer memberId;
}
