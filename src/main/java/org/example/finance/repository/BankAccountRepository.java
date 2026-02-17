package org.example.finance.repository;

import org.example.finance.domain.BankAccount;

import java.util.List;
import java.util.Optional;

/**
 * Репозиторий для работы со счетами.
 * DIP: Сервисы зависят от абстракции, а не от конкретной реализации.
 */
public interface BankAccountRepository {
    BankAccount save(BankAccount account);
    Optional<BankAccount> findById(String id);
    List<BankAccount> findAll();
    void deleteById(String id);
    boolean existsById(String id);
}
