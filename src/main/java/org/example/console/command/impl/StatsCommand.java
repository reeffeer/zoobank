package org.example.console.command.impl;

import com.google.inject.Inject;
import org.example.console.command.Command;
import org.example.console.command.CommandContext;
import org.example.console.command.CommandRequest;

import java.util.List;
import java.util.Map;

public class StatsCommand extends BaseCommand implements Command {
    @Inject
    public StatsCommand() {}

    @Override
    public String name() {
        return "stats";
    }

    @Override
    public void execute(CommandContext context, CommandRequest request) {
        Map<String, List<Long>> all = context.stats().getAllTimings();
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

