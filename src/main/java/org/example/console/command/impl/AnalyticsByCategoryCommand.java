package org.example.console.command.impl;

import com.google.inject.Inject;
import org.example.console.command.Command;
import org.example.console.command.CommandContext;
import org.example.console.command.CommandRequest;
import org.example.finance.domain.Category;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

public class AnalyticsByCategoryCommand extends BaseCommand implements Command {
    @Inject
    public AnalyticsByCategoryCommand() {}

    @Override
    public String name() {
        return "analytics-by-category";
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
        Map<String, BigDecimal> byCat = context.analytics().groupedByCategory(from, to);
        System.out.println("--- По категориям ---");
        byCat.forEach((catId, sum) -> {
            String name = context.categories().getById(catId).map(Category::getName).orElse(catId);
            System.out.printf("  %s: %s ₽%n", name, sum);
        });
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

