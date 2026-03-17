package org.example.finance.repository.impl;

import com.google.inject.Singleton;
import org.example.finance.domain.Category;
import org.example.finance.domain.OperationType;
import org.example.finance.repository.CategoryRepository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * Реализация репозитория категорий в памяти.
 */
@Singleton
public class InMemoryCategoryRepository implements CategoryRepository {
    private final Map<String, Category> storage = new ConcurrentHashMap<>();

    @Override
    public Category save(Category category) {
        storage.put(category.getId(), category);
        return category;
    }

    @Override
    public Optional<Category> findById(String id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Category> findAll() {
        return Collections.unmodifiableList(new ArrayList<>(storage.values()));
    }

    @Override
    public List<Category> findByType(OperationType type) {
        return storage.values().stream()
                .filter(c -> c.getType() == type)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(String id) {
        storage.remove(id);
    }

    @Override
    public boolean existsById(String id) {
        return storage.containsKey(id);
    }
}
