package org.example.finance.di;

import com.google.inject.AbstractModule;
import org.example.console.command.CommandDispatcher;
import org.example.console.command.CommandExecutor;
import org.example.console.command.CommandFactory;
import org.example.console.command.DefaultCommandFactory;
import org.example.console.command.impl.*;
import org.example.finance.BalanceRecalculator;
import org.example.finance.facade.*;
import org.example.finance.io.DataApplier;
import org.example.finance.io.importing.CsvDataImporter;
import org.example.finance.io.importing.DataImporterFactory;
import org.example.finance.io.importing.JsonDataImporter;
import org.example.finance.io.importing.YamlDataImporter;
import org.example.finance.repository.BankAccountRepository;
import org.example.finance.repository.CategoryRepository;
import org.example.finance.repository.OperationRepository;
import org.example.finance.repository.impl.InMemoryBankAccountRepository;
import org.example.finance.repository.impl.InMemoryCategoryRepository;
import org.example.finance.repository.impl.InMemoryOperationRepository;
import org.example.finance.service.*;
import org.example.finance.service.impl.UuidIdGenerator;

/**
 * Guice-модуль для конфигурации DI контейнера.
 * Все зависимости привязываются к реализациям здесь.
 */
public class FinanceModule extends AbstractModule {
    @Override
    protected void configure() {
        // Репозитории
        bind(BankAccountRepository.class).to(InMemoryBankAccountRepository.class);
        bind(CategoryRepository.class).to(InMemoryCategoryRepository.class);
        bind(OperationRepository.class).to(InMemoryOperationRepository.class);

        // Вспомогательные сервисы
        bind(IdGenerator.class).to(UuidIdGenerator.class);

        // Сервисы (Guice создаст зависимости автоматически через конструктор)
        bind(BankAccountService.class);
        bind(CategoryService.class);
        bind(OperationService.class);
        bind(BalanceRecalculator.class);
        bind(DataExportImportService.class);
        bind(StatisticsService.class);

        // Facade слой
        bind(BankAccountFacade.class);
        bind(CategoryFacade.class);
        bind(OperationFacade.class);
        bind(AnalyticsFacade.class);
        bind(DataIOFacade.class);

        // Template Method: импорт + фабрика импортера
        bind(DataApplier.class);
        bind(CsvDataImporter.class);
        bind(JsonDataImporter.class);
        bind(YamlDataImporter.class);
        bind(DataImporterFactory.class);

        // Command pattern: диспетчер/исполнитель/фабрика + команды
        bind(CommandExecutor.class);
        bind(CommandDispatcher.class);
        bind(CommandFactory.class).to(DefaultCommandFactory.class);
        bind(DefaultCommandFactory.class);

        bind(HelpCommand.class);
        bind(UnknownCommand.class);

        bind(AccountListCommand.class);
        bind(AccountAddCommand.class);
        bind(AccountEditCommand.class);
        bind(AccountDeleteCommand.class);

        bind(CategoryListCommand.class);
        bind(CategoryAddCommand.class);
        bind(CategoryEditCommand.class);
        bind(CategoryDeleteCommand.class);

        bind(OperationListCommand.class);
        bind(OperationAddCommand.class);
        bind(OperationDeleteCommand.class);

        bind(AnalyticsPeriodCommand.class);
        bind(AnalyticsByCategoryCommand.class);
        bind(AnalyticsSummaryCommand.class);

        bind(ExportCommand.class);
        bind(ImportCommand.class);
        bind(BalanceRecalcCommand.class);
        bind(StatsCommand.class);
        bind(StatsClearCommand.class);
    }
}
