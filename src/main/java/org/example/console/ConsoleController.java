package org.example.console;

import com.google.inject.Inject;
import org.example.console.command.CommandContext;
import org.example.console.command.CommandDispatcher;
import org.example.console.command.CommandRequest;
import org.example.finance.BalanceRecalculator;
import org.example.finance.facade.*;
import org.example.finance.service.StatisticsService;

import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/**
 * Интерактивный консольный контроллер.
 */
public class ConsoleController {
    private final CommandDispatcher commandDispatcher;
    private final BankAccountFacade bankAccountFacade;
    private final CategoryFacade categoryFacade;
    private final OperationFacade operationFacade;
    private final AnalyticsFacade analyticsFacade;
    private final DataIOFacade dataIOFacade;
    private final BalanceRecalculator balanceRecalculator;
    private final StatisticsService statisticsService;

    private final Scanner scanner = new Scanner(System.in, "UTF-8");
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    @Inject
    public ConsoleController(CommandDispatcher commandDispatcher,
                             BankAccountFacade bankAccountFacade,
                             CategoryFacade categoryFacade,
                             OperationFacade operationFacade,
                             AnalyticsFacade analyticsFacade,
                             DataIOFacade dataIOFacade,
                             BalanceRecalculator balanceRecalculator,
                             StatisticsService statisticsService) {
        this.commandDispatcher = commandDispatcher;
        this.bankAccountFacade = bankAccountFacade;
        this.categoryFacade = categoryFacade;
        this.operationFacade = operationFacade;
        this.analyticsFacade = analyticsFacade;
        this.dataIOFacade = dataIOFacade;
        this.balanceRecalculator = balanceRecalculator;
        this.statisticsService = statisticsService;
    }

    public void run() {
        printWelcome();
        CommandContext context = new CommandContext(
                scanner,
                DATE_FORMAT,
                bankAccountFacade,
                categoryFacade,
                operationFacade,
                analyticsFacade,
                dataIOFacade,
                balanceRecalculator,
                statisticsService
        );
        while (true) {
            String cmd = readLine("> ").trim();
            if (cmd.isEmpty()) continue;
            String lowered = cmd.toLowerCase();
            if ("exit".equals(lowered) || "quit".equals(lowered) || "q".equals(lowered)) {
                System.out.println("Выход из приложения.");
                break;
            }
            try {
                commandDispatcher.dispatch(context, new CommandRequest(cmd));
            } catch (Exception e) {
                System.err.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private void printWelcome() {
        System.out.println("\n=== ТигрБанк: Учёт финансов ===");
        System.out.println("Введите help для справки по командам.\n");
        printMenu();
    }

    private void printMenu() {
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

    private String readLine(String prompt) {
        if (!prompt.isEmpty() && !"> ".equals(prompt)) {
            System.out.print(prompt + "> ");
        } else {
            System.out.print(prompt);
        }
        return scanner.nextLine();
    }
}
