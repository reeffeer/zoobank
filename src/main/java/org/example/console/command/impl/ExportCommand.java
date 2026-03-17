package org.example.console.command.impl;

import com.google.inject.Inject;
import org.example.console.command.Command;
import org.example.console.command.CommandContext;
import org.example.console.command.CommandRequest;

import java.io.File;

public class ExportCommand extends BaseCommand implements Command {
    @Inject
    public ExportCommand() {}

    @Override
    public String name() {
        return "export";
    }

    @Override
    public void execute(CommandContext context, CommandRequest request) throws Exception {
        String format = request.arg(1);
        if (format == null) {
            System.out.println("Использование: export <csv|yaml|json> [путь]");
            return;
        }
        String path = request.arg(2);
        if (path == null) {
            path = "export." + format.toLowerCase();
        }
        context.dataIO().exportTo(format, path);
        System.out.println("Данные экспортированы в " + new File(path).getAbsolutePath());
    }
}

