package org.example.finance.export;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * DTO для экспорта и импорта данных.
 * Используется Jackson для сериализации в JSON/YAML.
 */
public class ExportData {
    public List<AccountExport> accounts = new ArrayList<>();
    public List<CategoryExport> categories = new ArrayList<>();
    public List<OperationExport> operations = new ArrayList<>();

    public static class AccountExport {
        public String id;
        public String name;
        public double balance;

        public AccountExport() {}

        public AccountExport(String id, String name, double balance) {
            this.id = id;
            this.name = name;
            this.balance = balance;
        }
    }

    public static class CategoryExport {
        public String id;
        public String type; // INCOME, EXPENSE
        public String name;

        public CategoryExport() {}

        public CategoryExport(String id, String type, String name) {
            this.id = id;
            this.type = type;
            this.name = name;
        }
    }

    public static class OperationExport {
        public String id;
        public String type;
        public String bankAccountId;
        public BigDecimal amount;
        public LocalDateTime date;
        public String description;
        public String categoryId;

        public OperationExport() {}

        public OperationExport(String id, String type, String bankAccountId, BigDecimal amount,
                               LocalDateTime date, String description, String categoryId) {
            this.id = id;
            this.type = type;
            this.bankAccountId = bankAccountId;
            this.amount = amount;
            this.date = date;
            this.description = description;
            this.categoryId = categoryId;
        }
    }
}
