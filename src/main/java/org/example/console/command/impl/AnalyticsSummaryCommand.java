package org.example.console.command.impl;

import com.google.inject.Inject;
import org.example.console.command.Command;
import org.example.console.command.CommandContext;
import org.example.console.command.CommandRequest;
import org.example.finance.domain.Category;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

public class AnalyticsSummaryCommand extends BaseCommand implements Command {
    @Inject
    public AnalyticsSummaryCommand() {}

    @Override
    public String name() {
        return "analytics-summary";
    }

    @Override
    public void execute(CommandContext context, CommandRequest request) {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime from = now.minusYears(10);
        LocalDateTime to = now.plusDays(1);
        BigDecimal diff = context.analytics().incomeExpenseDifference(from, to);
        Map<String, BigDecimal> byCat = context.analytics().groupedByCategory(from, to);
        System.out.println("--- Сводка (все данные) ---");
        System.out.printf("Общая разница доходов и расходов: %s ₽%n", diff);
        System.out.println("По категориям:");
        byCat.forEach((catId, sum) -> {
            String name = context.categories().getById(catId).map(Category::getName).orElse(catId);
            System.out.printf("  %s: %s ₽%n", name, sum);
        });
    }
}

