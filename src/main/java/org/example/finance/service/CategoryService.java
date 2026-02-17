package org.example.finance.service;

import com.google.inject.Inject;
import org.example.finance.domain.Category;
import org.example.finance.domain.OperationType;
import org.example.finance.repository.CategoryRepository;

import java.util.List;
import java.util.Optional;

/**
 * Сервис управления категориями.
 * SRP: Только операции с категориями.
 */
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final IdGenerator idGenerator;

    @Inject
    public CategoryService(CategoryRepository categoryRepository, IdGenerator idGenerator) {
        this.categoryRepository = categoryRepository;
        this.idGenerator = idGenerator;
    }

    public Category create(OperationType type, String name) {
        String id = idGenerator.generate();
        Category category = new Category(id, type, name);
        return categoryRepository.save(category);
    }

    public Optional<Category> getById(String id) {
        return categoryRepository.findById(id);
    }

    public List<Category> getAll() {
        return categoryRepository.findAll();
    }

    public List<Category> getByType(OperationType type) {
        return categoryRepository.findByType(type);
    }

    public Optional<Category> update(String id, String name) {
        return categoryRepository.findById(id)
                .map(category -> {
                    category.setName(name);
                    return categoryRepository.save(category);
                });
    }

    public boolean delete(String id) {
        if (!categoryRepository.existsById(id)) {
            return false;
        }
        categoryRepository.deleteById(id);
        return true;
    }
}
