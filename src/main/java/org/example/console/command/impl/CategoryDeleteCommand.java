package org.example.console.command.impl;

import com.google.inject.Inject;
import org.example.console.command.Command;
import org.example.console.command.CommandContext;
import org.example.console.command.CommandRequest;

public class CategoryDeleteCommand extends BaseCommand implements Command {
    @Inject
    public CategoryDeleteCommand() {}

    @Override
    public String name() {
        return "cat-del";
    }

    @Override
    public void execute(CommandContext context, CommandRequest request) {
        String id = request.arg(1);
        String catId = id != null ? id : readLine(context, "ID категории");
        if (context.categories().delete(catId)) {
            System.out.println("Категория удалена.");
        } else {
            System.out.println("Категория не найдена.");
        }
    }
}

