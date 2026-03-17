package org.example.finance.facade;

import com.google.inject.Inject;
import org.example.finance.domain.Operation;
import org.example.finance.domain.OperationType;
import org.example.finance.service.OperationService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Фасад для сценариев работы с операциями.
 */
public class OperationFacade {
    private final OperationService operationService;

    @Inject
    public OperationFacade(OperationService operationService) {
        this.operationService = operationService;
    }

    public Optional<Operation> create(OperationType type,
                                      String bankAccountId,
                                      BigDecimal amount,
                                      LocalDateTime date,
                                      String categoryId,
                                      String description) {
        return operationService.create(type, bankAccountId, amount, date, categoryId, description);
    }

    public Optional<Operation> getById(String id) {
        return operationService.getById(id);
    }

    public List<Operation> getAll() {
        return operationService.getAll();
    }

    public boolean delete(String id) {
        return operationService.delete(id);
    }
}

