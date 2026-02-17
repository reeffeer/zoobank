package org.example.finance.repository;

import org.example.finance.domain.Category;
import org.example.finance.domain.OperationType;

import java.util.List;
import java.util.Optional;

/**
 * Репозиторий для работы с категориями.
 */
public interface CategoryRepository {
    Category save(Category category);
    Optional<Category> findById(String id);
    List<Category> findAll();
    List<Category> findByType(OperationType type);
    void deleteById(String id);
    boolean existsById(String id);
}
