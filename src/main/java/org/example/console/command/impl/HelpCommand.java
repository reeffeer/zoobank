package org.example.console.command.impl;

import com.google.inject.Inject;
import org.example.console.command.Command;
import org.example.console.command.CommandContext;
import org.example.console.command.CommandRequest;

public class HelpCommand extends BaseCommand implements Command {
    @Inject
    public HelpCommand() {}

    @Override
    public String name() {
        return "help";
    }

    @Override
    public void execute(CommandContext context, CommandRequest request) {
        System.out.println("\n--- Меню ---");
        System.out.println("  Счета:        account-list | account-add | account-edit <id> | account-del <id>");
        System.out.println("  Категории:    cat-list | cat-add | cat-edit <id> | cat-del <id>");
        System.out.println("  Операции:     op-list | op-add | op-del <id>");
        System.out.println("  Аналитика:    analytics-period | analytics-by-category | analytics-summary");
        System.out.println("  Импорт/Экспорт: export <csv|yaml|json> <путь> | import <csv|yaml|json> <путь>");
        System.out.println("  Баланс:       balance-recalc [auto] [id]");
        System.out.println("  Статистика:   stats | stats-clear");
        System.out.println("  Выход:        exit | quit | q");
        System.out.println();
    }
}

