package org.example.console.command.impl;

import com.google.inject.Inject;
import org.example.console.command.Command;
import org.example.console.command.CommandContext;
import org.example.console.command.CommandRequest;
import org.example.finance.domain.BankAccount;

public class AccountAddCommand extends BaseCommand implements Command {
    @Inject
    public AccountAddCommand() {}

    @Override
    public String name() {
        return "account-add";
    }

    @Override
    public void execute(CommandContext context, CommandRequest request) {
        String name = request.arg(1);
        String n = (name != null) ? name : readLine(context, "Название счёта");
        double balance = 0;
        try {
            balance = Double.parseDouble(readLine(context, "Начальный баланс (0)").trim());
        } catch (NumberFormatException ignored) {}
        BankAccount a = context.bankAccounts().create(n, balance);
        System.out.println("Создан счёт: " + a);
    }
}

