package org.example.ledgerflow.repository;

import org.example.ledgerflow.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
    // 基礎 CRUD 已經由 JpaRepository 提供
}
