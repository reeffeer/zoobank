package org.example.finance.facade;

import com.google.inject.Inject;
import org.example.finance.service.OperationService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * Фасад аналитики: агрегирует аналитические сценарии.
 */
public class AnalyticsFacade {
    private final OperationService operationService;

    @Inject
    public AnalyticsFacade(OperationService operationService) {
        this.operationService = operationService;
    }

    public BigDecimal incomeExpenseDifference(LocalDateTime from, LocalDateTime to) {
        return operationService.getIncomeExpenseDifference(from, to);
    }

    public Map<String, BigDecimal> groupedByCategory(LocalDateTime from, LocalDateTime to) {
        return operationService.getGroupedByCategory(from, to);
    }
}

