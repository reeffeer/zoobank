package org.example.console;

import org.example.finance.BalanceRecalculator;
import org.example.finance.domain.BankAccount;
import org.example.finance.domain.Category;
import org.example.finance.domain.Operation;
import org.example.finance.domain.OperationType;
import org.example.finance.service.*;

import java.io.File;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Интерактивный консольный контроллер.
 */
public class ConsoleController {
    private final BankAccountService accountService;
    private final CategoryService categoryService;
    private final OperationService operationService;
    private final BalanceRecalculator balanceRecalculator;
    private final DataExportImportService exportImportService;
    private final StatisticsService statisticsService;

    private final Scanner scanner = new Scanner(System.in, "UTF-8");
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public ConsoleController(BankAccountService accountService,
                             CategoryService categoryService,
                             OperationService operationService,
                             BalanceRecalculator balanceRecalculator,
                             DataExportImportService exportImportService,
                             StatisticsService statisticsService) {
        this.accountService = accountService;
        this.categoryService = categoryService;
        this.operationService = operationService;
        this.balanceRecalculator = balanceRecalculator;
        this.exportImportService = exportImportService;
        this.statisticsService = statisticsService;
    }

    public void run() {
        printWelcome();
        while (true) {
            String cmd = readLine("> ").trim().toLowerCase();
            if (cmd.isEmpty()) continue;
            if ("exit".equals(cmd) || "quit".equals(cmd) || "q".equals(cmd)) {
                System.out.println("Выход из приложения.");
                break;
            }
            try {
                dispatchCommand(cmd);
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
        System.out.println("  Баланс:       balance-recalc [auto|manual] [id]");
        System.out.println("  Статистика:   stats | stats-clear");
        System.out.println("  Выход:        exit | quit | q");
        System.out.println();
    }

    private void dispatchCommand(String cmd) throws Exception {
        String[] parts = cmd.split("\\s+", 3);
        String action = parts[0];
        switch (action) {
            case "help":
                printMenu();
                break;
            case "account-list":
            case "accounts":
                measureAndRun("account-list", this::cmdAccountList);
                break;
            case "account-add":
            case "account-add-name":
                measureAndRun("account-add", () -> cmdAccountAdd(parts.length > 1 ? parts[1] : null));
                break;
            case "account-edit":
                measureAndRun("account-edit", () -> cmdAccountEdit(parts.length > 1 ? parts[1] : null));
                break;
            case "account-del":
                measureAndRun("account-del", () -> cmdAccountDel(parts.length > 1 ? parts[1] : null));
                break;
            case "cat-list":
            case "categories":
                measureAndRun("cat-list", this::cmdCategoryList);
                break;
            case "cat-add":
                measureAndRun("cat-add", () -> cmdCategoryAdd(parts));
                break;
            case "cat-edit":
                measureAndRun("cat-edit", () -> cmdCategoryEdit(parts.length > 1 ? parts[1] : null));
                break;
            case "cat-del":
                measureAndRun("cat-del", () -> cmdCategoryDel(parts.length > 1 ? parts[1] : null));
                break;
            case "op-list":
            case "operations":
                measureAndRun("op-list", this::cmdOperationList);
                break;
            case "op-add":
                measureAndRun("op-add", this::cmdOperationAdd);
                break;
            case "op-del":
                measureAndRun("op-del", () -> cmdOperationDel(parts.length > 1 ? parts[1] : null));
                break;
            case "analytics-period":
                measureAndRun("analytics-period", this::cmdAnalyticsPeriod);
                break;
            case "analytics-by-category":
                measureAndRun("analytics-by-category", this::cmdAnalyticsByCategory);
                break;
            case "analytics-summary":
                measureAndRun("analytics-summary", this::cmdAnalyticsSummary);
                break;
            case "export":
                measureAndRun("export", () -> cmdExport(parts));
                break;
            case "import":
                measureAndRun("import", () -> cmdImport(parts));
                break;
            case "balance-recalc":
                measureAndRun("balance-recalc", () -> cmdBalanceRecalc(parts));
                break;
            case "stats":
                cmdStats();
                break;
            case "stats-clear":
                statisticsService.clear();
                System.out.println("Статистика очищена.");
                break;
            default:
                System.out.println("Неизвестная команда. Введите help для справки.");
        }
    }

    private void measureAndRun(String scenario, Runnable runnable) {
        statisticsService.measure(scenario, runnable);
        long ms = statisticsService.getLastTimeMs(scenario);
        System.out.println("[Время: " + ms + " мс]");
    }

    private String readLine(String prompt) {
        if (!prompt.isEmpty() && !"> ".equals(prompt)) {
            System.out.print(prompt + "> ");
        } else {
            System.out.print(prompt);
        }
        return scanner.nextLine();
    }

    private void cmdAccountList() {
        List<BankAccount> list = accountService.getAll();
        if (list.isEmpty()) {
            System.out.println("Счета не найдены.");
            return;
        }
        System.out.println("--- Счета ---");
        for (BankAccount a : list) {
            System.out.printf("  %s | %s | %.2f ₽%n", a.getId(), a.getName(), a.getBalance());
        }
    }

    private void cmdAccountAdd(String name) {
        String n = name != null ? name : readLine("Название счёта");
        double balance = 0;
        try {
            balance = Double.parseDouble(readLine("Начальный баланс (0)").trim());
        } catch (NumberFormatException ignored) {}
        BankAccount a = accountService.create(n, balance);
        System.out.println("Создан счёт: " + a);
    }

    private void cmdAccountEdit(String id) {
        String accountId = id != null ? id : readLine("ID счёта");
        java.util.Optional<BankAccount> opt = accountService.getById(accountId);
        if (!opt.isPresent()) {
            System.out.println("Счёт не найден.");
            return;
        }
        String name = readLine("Новое название [" + opt.get().getName() + "]");
        if (!name.trim().isEmpty()) {
            accountService.update(accountId, name.trim());
            System.out.println("Счёт обновлён.");
        }
    }

    private void cmdAccountDel(String id) {
        String accountId = id != null ? id : readLine("ID счёта");
        if (accountService.delete(accountId)) {
            System.out.println("Счёт удалён.");
        } else {
            System.out.println("Счёт не найден или не может быть удалён.");
        }
    }

    private void cmdCategoryList() {
        List<Category> list = categoryService.getAll();
        if (list.isEmpty()) {
            System.out.println("Категории не найдены.");
            return;
        }
        System.out.println("--- Категории ---");
        for (Category c : list) {
            System.out.printf("  %s | %s | %s%n", c.getId(), c.getType(), c.getName());
        }
    }

    private void cmdCategoryAdd(String[] parts) {
        String typeStr = (parts != null && parts.length > 1) ? parts[1] : readLine("Тип (income/expense)");
        String name = (parts != null && parts.length > 2) ? parts[2] : readLine("Название категории");
        OperationType type = "income".equalsIgnoreCase(typeStr) ? OperationType.INCOME : OperationType.EXPENSE;
        Category c = categoryService.create(type, name);
        System.out.println("Создана категория: " + c);
    }

    private void cmdCategoryEdit(String id) {
        String catId = id != null ? id : readLine("ID категории");
        java.util.Optional<Category> opt = categoryService.getById(catId);
        if (!opt.isPresent()) {
            System.out.println("Категория не найдена.");
            return;
        }
        String name = readLine("Новое название [" + opt.get().getName() + "]");
        if (!name.trim().isEmpty()) {
            categoryService.update(catId, name.trim());
            System.out.println("Категория обновлена.");
        }
    }

    private void cmdCategoryDel(String id) {
        String catId = id != null ? id : readLine("ID категории");
        if (categoryService.delete(catId)) {
            System.out.println("Категория удалена.");
        } else {
            System.out.println("Категория не найдена.");
        }
    }

    private void cmdOperationList() {
        List<Operation> list = operationService.getAll();
        if (list.isEmpty()) {
            System.out.println("Операции не найдены.");
            return;
        }
        System.out.println("--- Операции ---");
        for (Operation o : list) {
            String desc = o.getDescription() != null ? o.getDescription() : "";
            System.out.printf("  %s | %s | %s | %s | %s | %s%n",
                    o.getId(), o.getType(), o.getAmount(), o.getDate(), o.getCategoryId(), desc);
        }
    }

    private void cmdOperationAdd() {
        cmdAccountList();
        String accountId = readLine("ID счёта");
        cmdCategoryList();
        String categoryId = readLine("ID категории");
        String typeStr = readLine("Тип (income/expense)");
        OperationType type = "income".equalsIgnoreCase(typeStr) ? OperationType.INCOME : OperationType.EXPENSE;
        String amountStr = readLine("Сумма");
        BigDecimal amount = new BigDecimal(amountStr.trim());
        String dateStr = readLine("Дата (yyyy-MM-dd HH:mm) или пусто для сейчас");
        LocalDateTime date = LocalDateTime.now();
        if (!dateStr.trim().isEmpty()) {
            try {
                date = LocalDateTime.parse(dateStr.trim(), DATE_FORMAT);
            } catch (DateTimeParseException e) {
                System.out.println("Неверный формат даты, использовано текущее время.");
            }
        }
        String description = readLine("Описание (необязательно)");
        java.util.Optional<Operation> op = operationService.create(type, accountId, amount, date, categoryId, description.isEmpty() ? null : description);
        if (op.isPresent()) {
            System.out.println("Создана операция: " + op.get());
        } else {
            System.out.println("Ошибка: счёт или категория не найдены, либо тип категории не совпадает.");
        }
    }

    private void cmdOperationDel(String id) {
        String opId = id != null ? id : readLine("ID операции");
        if (operationService.delete(opId)) {
            System.out.println("Операция удалена.");
        } else {
            System.out.println("Операция не найдена.");
        }
    }

    private void cmdAnalyticsPeriod() {
        String fromStr = readLine("Начало периода (yyyy-MM-dd HH:mm)");
        String toStr = readLine("Конец периода (yyyy-MM-dd HH:mm)");
        LocalDateTime from = parseDateTime(fromStr);
        LocalDateTime to = parseDateTime(toStr);
        if (from == null || to == null) {
            System.out.println("Неверный формат даты.");
            return;
        }
        BigDecimal diff = operationService.getIncomeExpenseDifference(from, to);
        System.out.printf("Разница доходов и расходов за период: %s ₽%n", diff);
    }

    private void cmdAnalyticsByCategory() {
        String fromStr = readLine("Начало периода (yyyy-MM-dd HH:mm)");
        String toStr = readLine("Конец периода (yyyy-MM-dd HH:mm)");
        LocalDateTime from = parseDateTime(fromStr);
        LocalDateTime to = parseDateTime(toStr);
        if (from == null || to == null) {
            System.out.println("Неверный формат даты.");
            return;
        }
        Map<String, BigDecimal> byCat = operationService.getGroupedByCategory(from, to);
        System.out.println("--- По категориям ---");
        byCat.forEach((catId, sum) -> {
            String name = categoryService.getById(catId).map(Category::getName).orElse(catId);
            System.out.printf("  %s: %s ₽%n", name, sum);
        });
    }

    private void cmdAnalyticsSummary() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime from = now.minusYears(10);
        LocalDateTime to = now.plusDays(1);
        BigDecimal diff = operationService.getIncomeExpenseDifference(from, to);
        Map<String, BigDecimal> byCat = operationService.getGroupedByCategory(from, to);
        System.out.println("--- Сводка (все данные) ---");
        System.out.printf("Общая разница доходов и расходов: %s ₽%n", diff);
        System.out.println("По категориям:");
        byCat.forEach((catId, sum) -> {
            String name = categoryService.getById(catId).map(Category::getName).orElse(catId);
            System.out.printf("  %s: %s ₽%n", name, sum);
        });
    }

    private LocalDateTime parseDateTime(String s) {
        if (s == null || s.trim().isEmpty()) return null;
        try {
            return LocalDateTime.parse(s.trim(), DATE_FORMAT);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    private void cmdExport(String[] parts) {
        try {
            if (parts.length < 2) {
                System.out.println("Использование: export <csv|yaml|json> [путь]");
                return;
            }
            String format = parts[1].toLowerCase();
            String path = parts.length > 2 ? parts[2] : "export." + format;
            switch (format) {
                case "csv":
                    exportImportService.exportToCsv(path);
                    break;
                case "yaml":
                    exportImportService.exportToYaml(path);
                    break;
                case "json":
                    exportImportService.exportToJson(path);
                    break;
                default:
                    System.out.println("Формат должен быть csv, yaml или json.");
                    return;
            }
            System.out.println("Данные экспортированы в " + new File(path).getAbsolutePath());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void cmdImport(String[] parts) {
        try {
            if (parts.length < 2) {
                System.out.println("Использование: import <csv|yaml|json> [путь]");
                return;
            }
            String format = parts[1].toLowerCase();
            String path = parts.length > 2 ? parts[2] : "export." + format;
            File f = new File(path);
            if (!f.exists()) {
                System.out.println("Файл не найден: " + path);
                return;
            }
            switch (format) {
                case "csv":
                    exportImportService.importFromCsv(path);
                    break;
                case "yaml":
                    exportImportService.importFromYaml(path);
                    break;
                case "json":
                    exportImportService.importFromJson(path);
                    break;
                default:
                    System.out.println("Формат должен быть csv, yaml или json.");
                    return;
            }
            System.out.println("Данные импортированы из " + f.getAbsolutePath());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void cmdBalanceRecalc(String[] parts) {
        if (parts != null && parts.length >= 2 && "auto".equalsIgnoreCase(parts[1])) {
            List<BankAccount> accounts = accountService.getAll();
            for (BankAccount a : accounts) {
                double newBalance = balanceRecalculator.recalculate(a.getId());
                System.out.printf("Счёт %s: баланс пересчитан = %.2f ₽%n", a.getName(), newBalance);
            }
            System.out.println("Автоматический пересчёт завершён.");
        } else {
            String accountId = (parts != null && parts.length >= 2) ? parts[parts.length - 1] : readLine("ID счёта");
            try {
                double newBalance = balanceRecalculator.recalculate(accountId);
                System.out.printf("Баланс пересчитан: %.2f ₽%n", newBalance);
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private void cmdStats() {
        Map<String, List<Long>> all = statisticsService.getAllTimings();
        if (all.isEmpty()) {
            System.out.println("Статистика пуста.");
            return;
        }
        System.out.println("--- Статистика времени выполнения (мс) ---");
        all.forEach((name, times) -> {
            long last = times.get(times.size() - 1);
            double avg = times.stream().mapToLong(Long::longValue).average().orElse(0);
            System.out.printf("  %s: последнее=%d мс, среднее=%.1f мс, вызовов=%d%n",
                    name, last, avg, times.size());
        });
    }
}
