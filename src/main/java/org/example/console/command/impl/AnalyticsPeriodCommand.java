package org.example.console.command.impl;

import com.google.inject.Inject;
import org.example.console.command.Command;
import org.example.console.command.CommandContext;
import org.example.console.command.CommandRequest;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AnalyticsPeriodCommand extends BaseCommand implements Command {
    @Inject
    public AnalyticsPeriodCommand() {}

    @Override
    public String name() {
        return "analytics-period";
    }

    @Override
    public void execute(CommandContext context, CommandRequest request) {
        String fromStr = readLine(context, "Начало периода (yyyy-MM-dd HH:mm)");
        String toStr = readLine(context, "Конец периода (yyyy-MM-dd HH:mm)");
        LocalDateTime from = parseDateTime(context, fromStr);
        LocalDateTime to = parseDateTime(context, toStr);
        if (from == null || to == null) {
            System.out.println("Неверный формат даты.");
            return;
        }
        BigDecimal diff = context.analytics().incomeExpenseDifference(from, to);
        System.out.printf("Разница доходов и расходов за период: %s ₽%n", diff);
    }

    private LocalDateTime parseDateTime(CommandContext context, String s) {
        if (s == null || s.trim().isEmpty()) return null;
        try {
            return LocalDateTime.parse(s.trim(), context.dateFormat());
        } catch (Exception e) {
            return null;
        }
    }
}

