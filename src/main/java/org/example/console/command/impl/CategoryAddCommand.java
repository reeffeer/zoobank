package org.example.console.command.impl;

import com.google.inject.Inject;
import org.example.console.command.Command;
import org.example.console.command.CommandContext;
import org.example.console.command.CommandRequest;
import org.example.finance.domain.Category;
import org.example.finance.domain.OperationType;

public class CategoryAddCommand extends BaseCommand implements Command {
    @Inject
    public CategoryAddCommand() {}

    @Override
    public String name() {
        return "cat-add";
    }

    @Override
    public void execute(CommandContext context, CommandRequest request) {
        String typeStr = request.arg(1);
        String name = request.arg(2);
        String t = typeStr != null ? typeStr : readLine(context, "Тип (income/expense)");
        String n = name != null ? name : readLine(context, "Название категории");
        OperationType type = "income".equalsIgnoreCase(t) ? OperationType.INCOME : OperationType.EXPENSE;
        Category c = context.categories().create(type, n);
        System.out.println("Создана категория: " + c);
    }
}

