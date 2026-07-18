package org.example.ledgerflow.repository;

import org.example.ledgerflow.model.Record;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecordRepository extends JpaRepository<Record, Long> {
    // JPA 自動轉成 SQL: SELECT * FROM record WHERE group_id = ?
    List<Record> findByGroupId(Integer groupId);
}
