package org.example.console.command;

import com.google.inject.Inject;
import org.example.console.command.impl.*;

/**
 * Реализация фабрики команд (Factory Method).
 * Содержит правила алиасов и выбора конкретной реализации.
 */
public class DefaultCommandFactory implements CommandFactory {
    private final HelpCommand help;
    private final AccountListCommand accountList;
    private final AccountAddCommand accountAdd;
    private final AccountEditCommand accountEdit;
    private final AccountDeleteCommand accountDelete;
    private final CategoryListCommand categoryList;
    private final CategoryAddCommand categoryAdd;
    private final CategoryEditCommand categoryEdit;
    private final CategoryDeleteCommand categoryDelete;
    private final OperationListCommand operationList;
    private final OperationAddCommand operationAdd;
    private final OperationDeleteCommand operationDelete;
    private final AnalyticsPeriodCommand analyticsPeriod;
    private final AnalyticsByCategoryCommand analyticsByCategory;
    private final AnalyticsSummaryCommand analyticsSummary;
    private final ExportCommand export;
    private final ImportCommand importCmd;
    private final BalanceRecalcCommand balanceRecalc;
    private final StatsCommand stats;
    private final StatsClearCommand statsClear;
    private final UnknownCommand unknown;

    @Inject
    public DefaultCommandFactory(HelpCommand help,
                                 AccountListCommand accountList,
                                 AccountAddCommand accountAdd,
                                 AccountEditCommand accountEdit,
                                 AccountDeleteCommand accountDelete,
                                 CategoryListCommand categoryList,
                                 CategoryAddCommand categoryAdd,
                                 CategoryEditCommand categoryEdit,
                                 CategoryDeleteCommand categoryDelete,
                                 OperationListCommand operationList,
                                 OperationAddCommand operationAdd,
                                 OperationDeleteCommand operationDelete,
                                 AnalyticsPeriodCommand analyticsPeriod,
                                 AnalyticsByCategoryCommand analyticsByCategory,
                                 AnalyticsSummaryCommand analyticsSummary,
                                 ExportCommand export,
                                 ImportCommand importCmd,
                                 BalanceRecalcCommand balanceRecalc,
                                 StatsCommand stats,
                                 StatsClearCommand statsClear,
                                 UnknownCommand unknown) {
        this.help = help;
        this.accountList = accountList;
        this.accountAdd = accountAdd;
        this.accountEdit = accountEdit;
        this.accountDelete = accountDelete;
        this.categoryList = categoryList;
        this.categoryAdd = categoryAdd;
        this.categoryEdit = categoryEdit;
        this.categoryDelete = categoryDelete;
        this.operationList = operationList;
        this.operationAdd = operationAdd;
        this.operationDelete = operationDelete;
        this.analyticsPeriod = analyticsPeriod;
        this.analyticsByCategory = analyticsByCategory;
        this.analyticsSummary = analyticsSummary;
        this.export = export;
        this.importCmd = importCmd;
        this.balanceRecalc = balanceRecalc;
        this.stats = stats;
        this.statsClear = statsClear;
        this.unknown = unknown;
    }

    @Override
    public Command create(String action) {
        if (action == null) return unknown;
        switch (action.toLowerCase()) {
            case "help":
                return help;
            case "account-list":
            case "accounts":
                return accountList;
            case "account-add":
            case "account-add-name":
                return accountAdd;
            case "account-edit":
                return accountEdit;
            case "account-del":
                return accountDelete;
            case "cat-list":
            case "categories":
                return categoryList;
            case "cat-add":
                return categoryAdd;
            case "cat-edit":
                return categoryEdit;
            case "cat-del":
                return categoryDelete;
            case "op-list":
            case "operations":
                return operationList;
            case "op-add":
                return operationAdd;
            case "op-del":
                return operationDelete;
            case "analytics-period":
                return analyticsPeriod;
            case "analytics-by-category":
                return analyticsByCategory;
            case "analytics-summary":
                return analyticsSummary;
            case "export":
                return export;
            case "import":
                return importCmd;
            case "balance-recalc":
                return balanceRecalc;
            case "stats":
                return stats;
            case "stats-clear":
                return statsClear;
            default:
                return unknown;
        }
    }
}

