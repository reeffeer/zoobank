package org.example.console.command.impl;

import com.google.inject.Inject;
import org.example.console.command.Command;
import org.example.console.command.CommandContext;
import org.example.console.command.CommandRequest;
import org.example.finance.domain.BankAccount;

import java.util.Optional;

public class AccountEditCommand extends BaseCommand implements Command {
    @Inject
    public AccountEditCommand() {}

    @Override
    public String name() {
        return "account-edit";
    }

    @Override
    public void execute(CommandContext context, CommandRequest request) {
        String id = request.arg(1);
        String accountId = id != null ? id : readLine(context, "ID счёта");
        Optional<BankAccount> opt = context.bankAccounts().getById(accountId);
        if (!opt.isPresent()) {
            System.out.println("Счёт не найден.");
            return;
        }
        String name = readLine(context, "Новое название [" + opt.get().getName() + "]");
        if (!name.trim().isEmpty()) {
            context.bankAccounts().rename(accountId, name.trim());
            System.out.println("Счёт обновлён.");
        }
    }
}

