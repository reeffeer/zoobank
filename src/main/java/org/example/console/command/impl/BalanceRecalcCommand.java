package org.example.console.command.impl;

import com.google.inject.Inject;
import org.example.console.command.Command;
import org.example.console.command.CommandContext;
import org.example.console.command.CommandRequest;
import org.example.finance.domain.BankAccount;

import java.util.List;

public class BalanceRecalcCommand extends BaseCommand implements Command {
    @Inject
    public BalanceRecalcCommand() {}

    @Override
    public String name() {
        return "balance-recalc";
    }

    @Override
    public void execute(CommandContext context, CommandRequest request) {
        String mode = request.arg(1);
        if ("auto".equalsIgnoreCase(mode)) {
            List<BankAccount> accounts = context.bankAccounts().getAll();
            for (BankAccount a : accounts) {
                double newBalance = context.balanceRecalculator().recalculate(a.getId());
                System.out.printf("Счёт %s: баланс пересчитан = %.2f ₽%n", a.getName(), newBalance);
            }
            System.out.println("Автоматический пересчёт завершён.");
            return;
        }

        String accountId = request.arg(1);
        if (accountId == null) {
            accountId = readLine(context, "ID счёта");
        }
        try {
            double newBalance = context.balanceRecalculator().recalculate(accountId);
            System.out.printf("Баланс пересчитан: %.2f ₽%n", newBalance);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}

