package org.example.finance.repository;

import org.example.finance.domain.Operation;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Репозиторий для работы с операциями.
 */
public interface OperationRepository {
    Operation save(Operation operation);
    Optional<Operation> findById(String id);
    List<Operation> findAll();
    List<Operation> findByBankAccountId(String bankAccountId);
    List<Operation> findByCategoryId(String categoryId);
    List<Operation> findByPeriod(LocalDateTime from, LocalDateTime to);
    List<Operation> findByBankAccountAndPeriod(String bankAccountId, LocalDateTime from, LocalDateTime to);
    void deleteById(String id);
    boolean existsById(String id);
}
