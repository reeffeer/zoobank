package org.example.console.command.impl;

import com.google.inject.Inject;
import org.example.console.command.Command;
import org.example.console.command.CommandContext;
import org.example.console.command.CommandRequest;

import java.io.File;

public class ImportCommand extends BaseCommand implements Command {
    @Inject
    public ImportCommand() {}

    @Override
    public String name() {
        return "import";
    }

    @Override
    public void execute(CommandContext context, CommandRequest request) throws Exception {
        String format = request.arg(1);
        if (format == null) {
            System.out.println("Использование: import <csv|yaml|json> [путь]");
            return;
        }
        String path = request.arg(2);
        if (path == null) {
            path = "export." + format.toLowerCase();
        }
        File f = new File(path);
        if (!f.exists()) {
            System.out.println("Файл не найден: " + path);
            return;
        }
        context.dataIO().importFrom(format, path);
        System.out.println("Данные импортированы из " + f.getAbsolutePath());
    }
}

