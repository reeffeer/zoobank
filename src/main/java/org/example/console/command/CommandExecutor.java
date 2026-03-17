package org.example.console.command;

import com.google.inject.Inject;
import org.example.finance.service.StatisticsService;

/**
 * Исполнитель команд: применяет измерение времени сценариев.
 */
public class CommandExecutor {
    private final StatisticsService statisticsService;

    @Inject
    public CommandExecutor(StatisticsService statisticsService) {
        this.statisticsService = statisticsService;
    }

    public void execute(Command command, CommandContext context, CommandRequest request) throws Exception {
        String scenario = command.name();
        final Exception[] error = new Exception[1];
        statisticsService.measure(scenario, () -> {
            try {
                command.execute(context, request);
            } catch (Exception e) {
                error[0] = e;
            }
        });
        long ms = statisticsService.getLastTimeMs(scenario);
        System.out.println("[Время: " + ms + " мс]");
        if (error[0] != null) {
            throw error[0];
        }
    }
}

