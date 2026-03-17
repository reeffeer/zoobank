package org.example.console.command;

/**
 * Фабричный метод для создания/получения команды по имени.
 */
public interface CommandFactory {
    Command create(String action);
}

