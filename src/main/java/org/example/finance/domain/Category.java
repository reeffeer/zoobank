package org.example.finance.domain;

import java.util.Objects;

/**
 * Категория для классификации операций.
 * Может быть категорией дохода или расхода.
 */
public class Category {
    private final String id;
    private final OperationType type;
    private String name;

    public Category(String id, OperationType type, String name) {
        this.id = Objects.requireNonNull(id, "id не может быть null");
        this.type = Objects.requireNonNull(type, "type не может быть null");
        this.name = Objects.requireNonNull(name, "name не может быть null");
    }

    public String getId() {
        return id;
    }

    public OperationType getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = Objects.requireNonNull(name, "name не может быть null");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Category category = (Category) o;
        return Objects.equals(id, category.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Category{id='%s', type=%s, name='%s'}", id, type, name);
    }
}
