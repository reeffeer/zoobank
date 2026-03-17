package org.example.console.command;

import org.example.finance.BalanceRecalculator;
import org.example.finance.facade.*;
import org.example.finance.service.StatisticsService;

import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class CommandContext {
    private final Scanner scanner;
    private final DateTimeFormatter dateFormat;

    private final BankAccountFacade bankAccountFacade;
    private final CategoryFacade categoryFacade;
    private final OperationFacade operationFacade;
    private final AnalyticsFacade analyticsFacade;
    private final DataIOFacade dataIOFacade;
    private final BalanceRecalculator balanceRecalculator;
    private final StatisticsService statisticsService;

    public CommandContext(Scanner scanner,
                          DateTimeFormatter dateFormat,
                          BankAccountFacade bankAccountFacade,
                          CategoryFacade categoryFacade,
                          OperationFacade operationFacade,
                          AnalyticsFacade analyticsFacade,
                          DataIOFacade dataIOFacade,
                          BalanceRecalculator balanceRecalculator,
                          StatisticsService statisticsService) {
        this.scanner = scanner;
        this.dateFormat = dateFormat;
        this.bankAccountFacade = bankAccountFacade;
        this.categoryFacade = categoryFacade;
        this.operationFacade = operationFacade;
        this.analyticsFacade = analyticsFacade;
        this.dataIOFacade = dataIOFacade;
        this.balanceRecalculator = balanceRecalculator;
        this.statisticsService = statisticsService;
    }

    public Scanner scanner() { return scanner; }
    public DateTimeFormatter dateFormat() { return dateFormat; }

    public BankAccountFacade bankAccounts() { return bankAccountFacade; }
    public CategoryFacade categories() { return categoryFacade; }
    public OperationFacade operations() { return operationFacade; }
    public AnalyticsFacade analytics() { return analyticsFacade; }
    public DataIOFacade dataIO() { return dataIOFacade; }

    public BalanceRecalculator balanceRecalculator() { return balanceRecalculator; }
    public StatisticsService stats() { return statisticsService; }
}

