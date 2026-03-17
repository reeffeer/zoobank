package org.example.finance.facade;

import com.google.inject.Inject;
import org.example.finance.domain.BankAccount;
import org.example.finance.service.BankAccountService;

import java.util.List;
import java.util.Optional;

/**
 * Фасад для сценариев работы со счетами.
 * Объединяет операции CRUD в одну точку входа.
 */
public class BankAccountFacade {
    private final BankAccountService bankAccountService;

    @Inject
    public BankAccountFacade(BankAccountService bankAccountService) {
        this.bankAccountService = bankAccountService;
    }

    public BankAccount create(String name, double initialBalance) {
        return bankAccountService.create(name, initialBalance);
    }

    public Optional<BankAccount> getById(String id) {
        return bankAccountService.getById(id);
    }

    public List<BankAccount> getAll() {
        return bankAccountService.getAll();
    }

    public Optional<BankAccount> rename(String id, String newName) {
        return bankAccountService.update(id, newName);
    }

    public boolean delete(String id) {
        return bankAccountService.delete(id);
    }
}

