package org.example.console.command.impl;

import com.google.inject.Inject;
import org.example.console.command.Command;
import org.example.console.command.CommandContext;
import org.example.console.command.CommandRequest;

public class OperationDeleteCommand extends BaseCommand implements Command {
    @Inject
    public OperationDeleteCommand() {}

    @Override
    public String name() {
        return "op-del";
    }

    @Override
    public void execute(CommandContext context, CommandRequest request) {
        String id = request.arg(1);
        String opId = id != null ? id : readLine(context, "ID операции");
        if (context.operations().delete(opId)) {
            System.out.println("Операция удалена.");
        } else {
            System.out.println("Операция не найдена.");
        }
    }
}

