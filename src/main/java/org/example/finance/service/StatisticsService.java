package org.example.finance.service;

import com.google.inject.Singleton;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Сервис измерения времени работы пользовательских сценариев.
 */
@Singleton
public class StatisticsService {
    private final Map<String, List<Long>> scenarioTimings = new ConcurrentHashMap<>();

    /**
     * Измеряет время выполнения операции и сохраняет результат.
     * @param scenarioName название сценария
     * @param runnable выполняемая операция
     */
    public void measure(String scenarioName, Runnable runnable) {
        long start = System.nanoTime();
        try {
            runnable.run();
        } finally {
            long elapsedMs = (System.nanoTime() - start) / 1_000_000;
            scenarioTimings.computeIfAbsent(scenarioName, k -> new ArrayList<>()).add(elapsedMs);
        }
    }

    /**
     * Получает время последнего выполнения сценария в мс.
     */
    public long getLastTimeMs(String scenarioName) {
        List<Long> times = scenarioTimings.get(scenarioName);
        return (times != null && !times.isEmpty()) ? times.get(times.size() - 1) : 0;
    }

    /**
     * Получает среднее время выполнения сценария в мс.
     */
    public double getAverageTimeMs(String scenarioName) {
        List<Long> times = scenarioTimings.get(scenarioName);
        if (times == null || times.isEmpty()) return 0;
        long sum = 0;
        for (Long t : times) sum += t;
        return (double) sum / times.size();
    }

    /**
     * Получает количество выполнений сценария.
     */
    public int getRunCount(String scenarioName) {
        List<Long> times = scenarioTimings.get(scenarioName);
        return (times != null) ? times.size() : 0;
    }

    public Map<String, List<Long>> getAllTimings() {
        return new ConcurrentHashMap<>(scenarioTimings);
    }

    public void clear() {
        scenarioTimings.clear();
    }
}
