package org.example.ledgerflow.repository;

import org.example.ledgerflow.model.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GroupRepository extends JpaRepository<Group, Integer> {
    // 基礎 CRUD 已經由 JpaRepository 提供

    // SELECT * FROM groups WHERE owner_id = ?
    List<Group> findByOwnerId(Integer ownerId);
}
