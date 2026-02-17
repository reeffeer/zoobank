package org.example.finance.service;

import com.google.inject.Inject;
import org.example.finance.domain.Category;
import org.example.finance.domain.Operation;
import org.example.finance.domain.OperationType;
import org.example.finance.repository.BankAccountRepository;
import org.example.finance.repository.CategoryRepository;
import org.example.finance.repository.OperationRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Сервис управления операциями.
 * SRP: Только операции с финансовыми операциями.
 * При создании операции обновляет баланс счёта.
 */
public class OperationService {
    private final OperationRepository operationRepository;
    private final BankAccountRepository accountRepository;
    private final CategoryRepository categoryRepository;
    private final IdGenerator idGenerator;

    @Inject
    public OperationService(OperationRepository operationRepository,
                            BankAccountRepository accountRepository,
                            CategoryRepository categoryRepository,
                            IdGenerator idGenerator) {
        this.operationRepository = operationRepository;
        this.accountRepository = accountRepository;
        this.categoryRepository = categoryRepository;
        this.idGenerator = idGenerator;
    }

    public Optional<Operation> create(OperationType type, String bankAccountId, BigDecimal amount,
                                      LocalDateTime date, String categoryId, String description) {
        if (!accountRepository.existsById(bankAccountId) || !categoryRepository.existsById(categoryId)) {
            return Optional.empty();
        }
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new IllegalArgumentException("Категория не найдена: " + categoryId));
        if (category.getType() != type) {
            return Optional.empty(); // категория должна соответствовать типу операции
        }

        String id = idGenerator.generate();
        Operation operation = new Operation(id, type, bankAccountId, amount, date, categoryId, description);
        operationRepository.save(operation);

        // Обновляем баланс счёта
        accountRepository.findById(bankAccountId).ifPresent(account -> {
            double delta = operation.getSignedAmount().doubleValue();
            account.updateBalance(delta);
            accountRepository.save(account);
        });

        return Optional.of(operation);
    }

    public Optional<Operation> getById(String id) {
        return operationRepository.findById(id);
    }

    public List<Operation> getAll() {
        return operationRepository.findAll();
    }

    public List<Operation> getByBankAccount(String bankAccountId) {
        return operationRepository.findByBankAccountId(bankAccountId);
    }

    public Optional<Operation> updateDescription(String id, String description) {
        return operationRepository.findById(id)
                .map(op -> {
                    op.setDescription(description);
                    return operationRepository.save(op);
                });
    }

    public boolean delete(String id) {
        return operationRepository.findById(id)
                .map(op -> {
                    // Откатываем баланс при удалении операции
                    accountRepository.findById(op.getBankAccountId()).ifPresent(account -> {
                        double delta = -op.getSignedAmount().doubleValue();
                        account.updateBalance(delta);
                        accountRepository.save(account);
                    });
                    operationRepository.deleteById(id);
                    return true;
                })
                .orElse(false);
    }

    /**
     * Аналитика: разница доходов и расходов за период.
     */
    public BigDecimal getIncomeExpenseDifference(LocalDateTime from, LocalDateTime to) {
        return operationRepository.findByPeriod(from, to).stream()
                .map(Operation::getSignedAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * Аналитика: группировка по категориям за период.
     */
    public Map<String, BigDecimal> getGroupedByCategory(LocalDateTime from, LocalDateTime to) {
        return operationRepository.findByPeriod(from, to).stream()
                .collect(Collectors.groupingBy(
                        Operation::getCategoryId,
                        Collectors.reducing(BigDecimal.ZERO, Operation::getSignedAmount, BigDecimal::add)
                ));
    }
}
