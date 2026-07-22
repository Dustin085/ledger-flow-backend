package org.example.ledgerflow.repository;

import org.example.ledgerflow.model.GroupMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GroupMemberRepository extends JpaRepository<GroupMember, Long> {
    // 透過 group_id, member_id 撈出 GroupMember，用來確認某人是否在某個 group 裡面
    Optional<GroupMember> findByGroupIdAndMemberId(Integer groupId, Integer memberId);

    // SQL 只發送 SELECT 1 ... LIMIT 1，效能更好且語意更直觀
    boolean existsByGroupIdAndMemberId(Integer groupId, Integer memberId);
}
