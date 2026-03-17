package org.example.console.command.impl;

import com.google.inject.Inject;
import org.example.console.command.Command;
import org.example.console.command.CommandContext;
import org.example.console.command.CommandRequest;

public class StatsClearCommand extends BaseCommand implements Command {
    @Inject
    public StatsClearCommand() {}

    @Override
    public String name() {
        return "stats-clear";
    }

    @Override
    public void execute(CommandContext context, CommandRequest request) {
        context.stats().clear();
        System.out.println("Статистика очищена.");
    }
}

