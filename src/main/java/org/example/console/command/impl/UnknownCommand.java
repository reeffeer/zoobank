package org.example.console.command.impl;

import com.google.inject.Inject;
import org.example.console.command.Command;
import org.example.console.command.CommandContext;
import org.example.console.command.CommandRequest;

public class UnknownCommand extends BaseCommand implements Command {
    @Inject
    public UnknownCommand() {}

    @Override
    public String name() {
        return "unknown";
    }

    @Override
    public void execute(CommandContext context, CommandRequest request) {
        System.out.println("Неизвестная команда. Введите help для справки.");
    }
}

