package org.example.ledgerflow.repository;

import org.example.ledgerflow.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
// JpaRepository 介紹: https://share.google/aimode/1LGRPPahW3m5VCeG9
public interface MemberRepository extends JpaRepository<Member, Integer> {

    // Query Methods 詳細介紹:
    // https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html

    // Spring Data JPA 的語意分析：它會自動幫你推斷出 SQL (以email搜尋)：
    // SELECT * FROM members WHERE email = ?
    Optional<Member> findByEmail(String email);
}
