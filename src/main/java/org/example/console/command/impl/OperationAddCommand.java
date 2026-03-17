package org.example.console.command.impl;

import com.google.inject.Inject;
import org.example.console.command.Command;
import org.example.console.command.CommandContext;
import org.example.console.command.CommandRequest;
import org.example.finance.domain.Operation;
import org.example.finance.domain.OperationType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.Optional;

public class OperationAddCommand extends BaseCommand implements Command {
    @Inject
    public OperationAddCommand() {}

    @Override
    public String name() {
        return "op-add";
    }

    @Override
    public void execute(CommandContext context, CommandRequest request) {
        // Показываем доступные варианты
        new AccountListCommand().execute(context, request);
        String accountId = readLine(context, "ID счёта");
        new CategoryListCommand().execute(context, request);
        String categoryId = readLine(context, "ID категории");

        String typeStr = readLine(context, "Тип (income/expense)");
        OperationType type = "income".equalsIgnoreCase(typeStr) ? OperationType.INCOME : OperationType.EXPENSE;

        String amountStr = readLine(context, "Сумма");
        BigDecimal amount = new BigDecimal(amountStr.trim());

        String dateStr = readLine(context, "Дата (yyyy-MM-dd HH:mm) или пусто для сейчас");
        LocalDateTime date = LocalDateTime.now();
        if (!dateStr.trim().isEmpty()) {
            try {
                date = LocalDateTime.parse(dateStr.trim(), context.dateFormat());
            } catch (DateTimeParseException e) {
                System.out.println("Неверный формат даты, использовано текущее время.");
            }
        }
        String description = readLine(context, "Описание (необязательно)");

        Optional<Operation> op = context.operations().create(
                type, accountId, amount, date, categoryId, description.isEmpty() ? null : description
        );
        if (op.isPresent()) {
            System.out.println("Создана операция: " + op.get());
        } else {
            System.out.println("Ошибка: счёт или категория не найдены, либо тип категории не совпадает.");
        }
    }
}

