package org.example.console.command.impl;

import org.example.console.command.CommandContext;

public abstract class BaseCommand {
    protected String readLine(CommandContext context, String prompt) {
        if (prompt != null && !prompt.isEmpty() && !"> ".equals(prompt)) {
            System.out.print(prompt + "> ");
        } else {
            System.out.print("> ");
        }
        return context.scanner().nextLine();
    }
}

