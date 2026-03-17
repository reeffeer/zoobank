package org.example.console.command.impl;

import com.google.inject.Inject;
import org.example.console.command.Command;
import org.example.console.command.CommandContext;
import org.example.console.command.CommandRequest;
import org.example.finance.domain.Category;

import java.util.Optional;

public class CategoryEditCommand extends BaseCommand implements Command {
    @Inject
    public CategoryEditCommand() {}

    @Override
    public String name() {
        return "cat-edit";
    }

    @Override
    public void execute(CommandContext context, CommandRequest request) {
        String id = request.arg(1);
        String catId = id != null ? id : readLine(context, "ID категории");
        Optional<Category> opt = context.categories().getById(catId);
        if (!opt.isPresent()) {
            System.out.println("Категория не найдена.");
            return;
        }
        String name = readLine(context, "Новое название [" + opt.get().getName() + "]");
        if (!name.trim().isEmpty()) {
            context.categories().rename(catId, name.trim());
            System.out.println("Категория обновлена.");
        }
    }
}

