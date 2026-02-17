package org.example.finance.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Финансовая операция (доход или расход).
 */
public class Operation {
    private final String id;
    private final OperationType type;
    private final String bankAccountId;
    private final BigDecimal amount;
    private final LocalDateTime date;
    private String description;
    private final String categoryId;

    public Operation(String id, OperationType type, String bankAccountId, BigDecimal amount,
                     LocalDateTime date, String categoryId, String description) {
        this.id = Objects.requireNonNull(id, "id не может быть null");
        this.type = Objects.requireNonNull(type, "type не может быть null");
        this.bankAccountId = Objects.requireNonNull(bankAccountId, "bankAccountId не может быть null");
        this.amount = Objects.requireNonNull(amount, "amount не может быть null");
        this.date = Objects.requireNonNull(date, "date не может быть null");
        this.categoryId = Objects.requireNonNull(categoryId, "categoryId не может быть null");
        this.description = description;
    }

    public Operation(String id, OperationType type, String bankAccountId, BigDecimal amount,
                     LocalDateTime date, String categoryId) {
        this(id, type, bankAccountId, amount, date, categoryId, null);
    }

    public String getId() {
        return id;
    }

    public OperationType getType() {
        return type;
    }

    public String getBankAccountId() {
        return bankAccountId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategoryId() {
        return categoryId;
    }

    /**
     * Возвращает сумму со знаком для учёта: доход — положительная, расход — отрицательная.
     */
    public BigDecimal getSignedAmount() {
        return type == OperationType.INCOME ? amount : amount.negate();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Operation operation = (Operation) o;
        return Objects.equals(id, operation.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Operation{id='%s', type=%s, amount=%s, date=%s, categoryId='%s'}",
                id, type, amount, date, categoryId);
    }
}
