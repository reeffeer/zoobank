package org.example;

import com.google.inject.Guice;
import com.google.inject.Injector;
import org.example.console.ConsoleController;
import org.example.finance.BalanceRecalculator;
import org.example.finance.di.FinanceModule;
import org.example.finance.service.BankAccountService;
import org.example.finance.service.CategoryService;
import org.example.finance.service.DataExportImportService;
import org.example.finance.service.OperationService;
import org.example.finance.service.StatisticsService;

/**
 * ТигрБанк — Модуль «Учёт финансов».
 * Консольное приложение с интерактивными командами.
 */
public class App {
    public static void main(String[] args) {
        Injector injector = Guice.createInjector(new FinanceModule());

        ConsoleController controller = new ConsoleController(
                injector.getInstance(BankAccountService.class),
                injector.getInstance(CategoryService.class),
                injector.getInstance(OperationService.class),
                injector.getInstance(BalanceRecalculator.class),
                injector.getInstance(DataExportImportService.class),
                injector.getInstance(StatisticsService.class)
        );

        controller.run();
    }
}
