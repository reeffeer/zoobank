package org.example.finance.domain;

import java.util.Objects;

/**
 * Банковский счёт.
 * Хранит идентификатор, название и текущий баланс.
 */
public class BankAccount {
    private final String id;
    private String name;
    private double balance;

    public BankAccount(String id, String name, double balance) {
        this.id = Objects.requireNonNull(id, "id не может быть null");
        this.name = Objects.requireNonNull(name, "name не может быть null");
        this.balance = balance;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = Objects.requireNonNull(name, "name не может быть null");
    }

    public double getBalance() {
        return balance;
    }

    /**
     * Изменяет баланс счёта.
     * @param delta величина изменения (положительная — пополнение, отрицательная — списание)
     */
    public void updateBalance(double delta) {
        this.balance += delta;
    }

    /**
     * Устанавливает баланс напрямую (для пересчёта).
     */
    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BankAccount that = (BankAccount) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("BankAccount{id='%s', name='%s', balance=%.2f}", id, name, balance);
    }
}
