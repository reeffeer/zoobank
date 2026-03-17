package org.example.console.command.impl;

import com.google.inject.Inject;
import org.example.console.command.Command;
import org.example.console.command.CommandContext;
import org.example.console.command.CommandRequest;
import org.example.finance.domain.Category;

import java.util.List;

public class CategoryListCommand extends BaseCommand implements Command {
    @Inject
    public CategoryListCommand() {}

    @Override
    public String name() {
        return "cat-list";
    }

    @Override
    public void execute(CommandContext context, CommandRequest request) {
        List<Category> list = context.categories().getAll();
        if (list.isEmpty()) {
            System.out.println("Категории не найдены.");
            return;
        }
        System.out.println("--- Категории ---");
        for (Category c : list) {
            System.out.printf("  %s | %s | %s%n", c.getId(), c.getType(), c.getName());
        }
    }
}

