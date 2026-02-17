package org.example.finance.di;

import com.google.inject.AbstractModule;
import org.example.finance.BalanceRecalculator;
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
    }
}
