package org.example.console.command.impl;

import com.google.inject.Inject;
import org.example.console.command.Command;
import org.example.console.command.CommandContext;
import org.example.console.command.CommandRequest;
import org.example.finance.domain.BankAccount;

import java.util.List;

public class AccountListCommand extends BaseCommand implements Command {
    @Inject
    public AccountListCommand() {}

    @Override
    public String name() {
        return "account-list";
    }

    @Override
    public void execute(CommandContext context, CommandRequest request) {
        List<BankAccount> list = context.bankAccounts().getAll();
        if (list.isEmpty()) {
            System.out.println("Счета не найдены.");
            return;
        }
        System.out.println("--- Счета ---");
        for (BankAccount a : list) {
            System.out.printf("  %s | %s | %.2f ₽%n", a.getId(), a.getName(), a.getBalance());
        }
    }
}

