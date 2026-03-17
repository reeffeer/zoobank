package org.example.console.command.impl;

import com.google.inject.Inject;
import org.example.console.command.Command;
import org.example.console.command.CommandContext;
import org.example.console.command.CommandRequest;

public class AccountDeleteCommand extends BaseCommand implements Command {
    @Inject
    public AccountDeleteCommand() {}

    @Override
    public String name() {
        return "account-del";
    }

    @Override
    public void execute(CommandContext context, CommandRequest request) {
        String id = request.arg(1);
        String accountId = id != null ? id : readLine(context, "ID счёта");
        if (context.bankAccounts().delete(accountId)) {
            System.out.println("Счёт удалён.");
        } else {
            System.out.println("Счёт не найден или не может быть удалён.");
        }
    }
}

