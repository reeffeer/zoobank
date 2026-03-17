package org.example.console.command;

/**
 * GoF Command: пользовательский сценарий как объект.
 */
public interface Command {
    /**
     * Каноническое имя команды (например, account-list).
     */
    String name();

    /**
     * Выполнить команду.
     */
    void execute(CommandContext context, CommandRequest request) throws Exception;
}

