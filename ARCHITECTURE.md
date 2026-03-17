# ТигрБанк — Модуль «Учёт финансов». Описание архитектуры

## Реализованный функционал

- **Доменная модель**: `BankAccount`, `Category`, `Operation` (с enum `OperationType`)
- **CRUD**: создание, редактирование, удаление счетов, категорий и операций
- **Аналитика**: разница доходов и расходов за период, группировка по категориям
- **Пересчёт баланса**: ручной пересчёт баланса счёта по операциям (`BalanceRecalculator`)
- **DI-контейнер**: Google Guice для внедрения зависимостей

*Примечание: используется in-memory хранилище. Замена на Redis возможна через новые реализации репозиториев.*

## Структура проекта

```
src/main/java/org/example/
├── App.java                          # Точка входа, демонстрация
└── finance/
    ├── BalanceRecalculator           # Пересчёт баланса
    ├── domain/
    │   ├── BankAccount               # Сущность счёта
    │   ├── Category                  # Сущность категории
    │   ├── Operation                 # Сущность операции
    │   └── OperationType             # Enum: INCOME, EXPENSE
    ├── di/
    │   └── FinanceModule             # Конфигурация Guice
    ├── repository/                   # Интерфейсы (абстракции)
    │   ├── BankAccountRepository
    │   ├── CategoryRepository
    │   └── OperationRepository
    ├── repository/impl/              # In-memory реализации
    │   ├── InMemoryBankAccountRepository
    │   ├── InMemoryCategoryRepository
    │   └── InMemoryOperationRepository
    └── service/
        ├── IdGenerator               # Интерфейс генератора ID
        ├── BankAccountService
        ├── CategoryService
        ├── OperationService
        └── impl/
            └── UuidIdGenerator
```

## Применение принципов SOLID

### S — Single Responsibility (Единственная ответственность)

| Класс | Ответственность |
|-------|------------------|
| `BankAccount`, `Category`, `Operation` | Хранение данных доменных сущностей |
| `BankAccountService` | Логика работы со счетами |
| `CategoryService` | Логика работы с категориями |
| `OperationService` | Логика работы с операциями и аналитика |
| `BalanceRecalculator` | Только пересчёт баланса по операциям |
| `IdGenerator` | Генерация уникальных ID |
| Репозитории | Хранение и извлечение данных |

### O — Open/Closed (Открытость/закрытость)

- Новые реализации репозиториев (например, Redis) добавляются без изменения сервисов.
- Расширение аналитики через новые методы в `OperationService` или отдельные классы.
- `IdGenerator` можно заменить (например, на счётчики) без изменения сервисов.

### L — Liskov Substitution (Подстановка Барбары Лисков)

- `InMemoryBankAccountRepository` и будущий `RedisBankAccountRepository` взаимозаменяемы при использовании интерфейса `BankAccountRepository`.
- То же для `CategoryRepository` и `OperationRepository`.

### I — Interface Segregation (Разделение интерфейсов)

- Интерфейсы репозиториев содержат только нужные методы.
- `IdGenerator` — отдельный минимальный интерфейс для генерации ID.

### D — Dependency Inversion (Инверсия зависимостей)

- Сервисы зависят от интерфейсов репозиториев (`BankAccountRepository`, `CategoryRepository`, `OperationRepository`), а не от их реализаций.
- Сервисы зависят от `IdGenerator`, а не от `UuidIdGenerator`.
- Конкретные реализации привязываются в `FinanceModule`.

## Консольные команды

После запуска доступны следующие команды:

| Команда | Описание |
|---------|----------|
| **Счета** | |
| `account-list` | Список счетов |
| `account-add` | Создать счёт |
| `account-edit <id>` | Редактировать счёт |
| `account-del <id>` | Удалить счёт |
| **Категории** | |
| `cat-list` | Список категорий |
| `cat-add` | Создать категорию |
| `cat-edit <id>` | Редактировать категорию |
| `cat-del <id>` | Удалить категорию |
| **Операции** | |
| `op-list` | Список операций |
| `op-add` | Добавить операцию |
| `op-del <id>` | Удалить операцию |
| **Аналитика** | |
| `analytics-period` | Разница доходов и расходов за период |
| `analytics-by-category` | Группировка по категориям за период |
| `analytics-summary` | Сводка по всем данным |
| **Импорт/Экспорт** | |
| `export csv <путь>` | Экспорт в CSV |
| `export yaml <путь>` | Экспорт в YAML |
| `export json <путь>` | Экспорт в JSON |
| `import csv <путь>` | Импорт из CSV |
| `import yaml <путь>` | Импорт из YAML |
| `import json <путь>` | Импорт из JSON |
| **Управление данными** | |
| `balance-recalc` | Ручной пересчёт баланса счёта |
| `balance-recalc auto` | Автоматический пересчёт всех счетов |
| **Статистика** | |
| `stats` | Время выполнения сценариев |
| `stats-clear` | Очистить статистику |
| **Выход** | |
| `exit`, `quit`, `q` | Выход из приложения |

После каждой команды выводится время её выполнения в миллисекундах.

## Запуск

```bash
mvn package org.apache.maven.plugins:maven-assembly-plugin:3.6.0:single
java -jar target/tigrbank-finance-jar-with-dependencies.jar
```

Или из IntelliJ IDEA: запуск класса `org.example.App`.
