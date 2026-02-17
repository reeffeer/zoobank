package org.example.finance.repository.impl;

import com.google.inject.Singleton;
import org.example.finance.domain.Operation;
import org.example.finance.repository.OperationRepository;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * Реализация репозитория операций в памяти.
 */
@Singleton
public class InMemoryOperationRepository implements OperationRepository {
    private final Map<String, Operation> storage = new ConcurrentHashMap<>();

    @Override
    public Operation save(Operation operation) {
        storage.put(operation.getId(), operation);
        return operation;
    }

    @Override
    public Optional<Operation> findById(String id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Operation> findAll() {
        return Collections.unmodifiableList(new ArrayList<>(storage.values()));
    }

    @Override
    public List<Operation> findByBankAccountId(String bankAccountId) {
        return storage.values().stream()
                .filter(op -> op.getBankAccountId().equals(bankAccountId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Operation> findByCategoryId(String categoryId) {
        return storage.values().stream()
                .filter(op -> op.getCategoryId().equals(categoryId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Operation> findByPeriod(LocalDateTime from, LocalDateTime to) {
        return storage.values().stream()
                .filter(op -> !op.getDate().isBefore(from) && !op.getDate().isAfter(to))
                .collect(Collectors.toList());
    }

    @Override
    public List<Operation> findByBankAccountAndPeriod(String bankAccountId, LocalDateTime from, LocalDateTime to) {
        return storage.values().stream()
                .filter(op -> op.getBankAccountId().equals(bankAccountId))
                .filter(op -> !op.getDate().isBefore(from) && !op.getDate().isAfter(to))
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
