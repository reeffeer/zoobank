package org.example;

import com.google.inject.Guice;
import com.google.inject.Injector;
import org.example.console.ConsoleController;
import org.example.finance.di.FinanceModule;

/**
 * ТигрБанк — Модуль «Учёт финансов».
 * Консольное приложение с интерактивными командами.
 */
public class App {
    public static void main(String[] args) {
        Injector injector = Guice.createInjector(new FinanceModule());
        injector.getInstance(ConsoleController.class).run();
    }
}
