package org.example.finance.facade;

import com.google.inject.Inject;
import org.example.finance.domain.Category;
import org.example.finance.domain.OperationType;
import org.example.finance.service.CategoryService;

import java.util.List;
import java.util.Optional;

/**
 * Фасад для сценариев работы с категориями.
 */
public class CategoryFacade {
    private final CategoryService categoryService;

    @Inject
    public CategoryFacade(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    public Category create(OperationType type, String name) {
        return categoryService.create(type, name);
    }

    public Optional<Category> getById(String id) {
        return categoryService.getById(id);
    }

    public List<Category> getAll() {
        return categoryService.getAll();
    }

    public List<Category> getByType(OperationType type) {
        return categoryService.getByType(type);
    }

    public Optional<Category> rename(String id, String newName) {
        return categoryService.update(id, newName);
    }

    public boolean delete(String id) {
        return categoryService.delete(id);
    }
}

