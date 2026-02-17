package org.example.finance;

import com.google.inject.Inject;
import org.example.finance.domain.BankAccount;
import org.example.finance.domain.Operation;
import org.example.finance.repository.BankAccountRepository;
import org.example.finance.repository.OperationRepository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Пересчёт баланса счёта по операциям.
 * SRP: Единственная ответственность — пересчёт.
 * ISP: Отдельный компонент для процедуры пересчёта.
 */
public class BalanceRecalculator {
    private final BankAccountRepository accountRepository;
    private final OperationRepository operationRepository;

    @Inject
    public BalanceRecalculator(BankAccountRepository accountRepository,
                               OperationRepository operationRepository) {
        this.accountRepository = accountRepository;
        this.operationRepository = operationRepository;
    }

    /**
     * Пересчитывает баланс указанного счёта на основе всех операций.
     * @return новый баланс
     */
    public double recalculate(String bankAccountId) {
        BankAccount account = accountRepository.findById(bankAccountId)
                .orElseThrow(() -> new IllegalArgumentException("Счёт не найден: " + bankAccountId));

        List<Operation> operations = operationRepository.findByBankAccountId(bankAccountId);
        BigDecimal total = operations.stream()
                .map(Operation::getSignedAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        double newBalance = total.doubleValue();
        account.setBalance(newBalance);
        accountRepository.save(account);
        return newBalance;
    }
}
