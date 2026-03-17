package org.example.finance.repository.impl;

import com.google.inject.Singleton;
import org.example.finance.domain.BankAccount;
import org.example.finance.repository.BankAccountRepository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
/**
 * Реализация репозитория счетов в памяти.
 * OCP: Можно заменить на RedisBankAccountRepository без изменения сервисов.
 */
@Singleton
public class InMemoryBankAccountRepository implements BankAccountRepository {
    private final Map<String, BankAccount> storage = new ConcurrentHashMap<>();

    @Override
    public BankAccount save(BankAccount account) {
        storage.put(account.getId(), account);
        return account;
    }

    @Override
    public Optional<BankAccount> findById(String id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<BankAccount> findAll() {
        return Collections.unmodifiableList(new ArrayList<>(storage.values()));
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
