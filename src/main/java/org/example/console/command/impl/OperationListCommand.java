package org.example.console.command.impl;

import com.google.inject.Inject;
import org.example.console.command.Command;
import org.example.console.command.CommandContext;
import org.example.console.command.CommandRequest;
import org.example.finance.domain.Operation;

import java.util.List;

public class OperationListCommand extends BaseCommand implements Command {
    @Inject
    public OperationListCommand() {}

    @Override
    public String name() {
        return "op-list";
    }

    @Override
    public void execute(CommandContext context, CommandRequest request) {
        List<Operation> list = context.operations().getAll();
        if (list.isEmpty()) {
            System.out.println("Операции не найдены.");
            return;
        }
        System.out.println("--- Операции ---");
        for (Operation o : list) {
            String desc = o.getDescription() != null ? o.getDescription() : "";
            System.out.printf("  %s | %s | %s | %s | %s | %s%n",
                    o.getId(), o.getType(), o.getAmount(), o.getDate(), o.getCategoryId(), desc);
        }
    }
}

