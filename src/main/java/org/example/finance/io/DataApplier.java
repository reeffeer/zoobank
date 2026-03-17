package org.example.finance.io;

import com.google.inject.Inject;
import org.example.finance.domain.BankAccount;
import org.example.finance.domain.Category;
import org.example.finance.domain.Operation;
import org.example.finance.domain.OperationType;
import org.example.finance.export.ExportData;
import org.example.finance.repository.BankAccountRepository;
import org.example.finance.repository.CategoryRepository;
import org.example.finance.repository.OperationRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 * Применение набора данных к хранилищу.
 * Выделено отдельно, чтобы Template Method импорта переиспользовал общий алгоритм обработки.
 */
public class DataApplier {
    private final BankAccountRepository accountRepository;
    private final CategoryRepository categoryRepository;
    private final OperationRepository operationRepository;

    @Inject
    public DataApplier(BankAccountRepository accountRepository,
                       CategoryRepository categoryRepository,
                       OperationRepository operationRepository) {
        this.accountRepository = accountRepository;
        this.categoryRepository = categoryRepository;
        this.operationRepository = operationRepository;
    }

    public void apply(ExportData data) {
        clearAll();

        for (ExportData.AccountExport a : data.accounts) {
            accountRepository.save(new BankAccount(a.id, a.name, a.balance));
        }
        for (ExportData.CategoryExport c : data.categories) {
            categoryRepository.save(new Category(c.id, OperationType.valueOf(c.type), c.name));
        }
        for (ExportData.OperationExport o : data.operations) {
            operationRepository.save(new Operation(
                    o.id,
                    OperationType.valueOf(o.type),
                    o.bankAccountId,
                    o.amount != null ? o.amount : BigDecimal.ZERO,
                    o.date != null ? o.date : LocalDateTime.now(),
                    o.categoryId,
                    o.description
            ));
        }
    }

    private void clearAll() {
        for (BankAccount a : new ArrayList<>(accountRepository.findAll())) {
            accountRepository.deleteById(a.getId());
        }
        for (Category c : new ArrayList<>(categoryRepository.findAll())) {
            categoryRepository.deleteById(c.getId());
        }
        for (Operation o : new ArrayList<>(operationRepository.findAll())) {
            operationRepository.deleteById(o.getId());
        }
    }
}

