package org.example.finance.service;

import com.google.inject.Inject;
import org.example.finance.domain.BankAccount;
import org.example.finance.repository.BankAccountRepository;

import java.util.List;
import java.util.Optional;

/**
 * Сервис управления счетами.
 * SRP: Только операции со счетами.
 * DIP: Зависит от BankAccountRepository (абстракция).
 */
public class BankAccountService {
    private final BankAccountRepository accountRepository;
    private final IdGenerator idGenerator;

    @Inject
    public BankAccountService(BankAccountRepository accountRepository, IdGenerator idGenerator) {
        this.accountRepository = accountRepository;
        this.idGenerator = idGenerator;
    }

    public BankAccount create(String name, double initialBalance) {
        String id = idGenerator.generate();
        BankAccount account = new BankAccount(id, name, initialBalance);
        return accountRepository.save(account);
    }

    public Optional<BankAccount> getById(String id) {
        return accountRepository.findById(id);
    }

    public List<BankAccount> getAll() {
        return accountRepository.findAll();
    }

    public Optional<BankAccount> update(String id, String name) {
        return accountRepository.findById(id)
                .map(account -> {
                    account.setName(name);
                    return accountRepository.save(account);
                });
    }

    public boolean delete(String id) {
        if (!accountRepository.existsById(id)) {
            return false;
        }
        accountRepository.deleteById(id);
        return true;
    }

    /**
     * Ручной пересчёт баланса по операциям (вызывается извне).
     */
    public void recalculateBalance(BankAccount account, double newBalance) {
        account.setBalance(newBalance);
        accountRepository.save(account);
    }
}
