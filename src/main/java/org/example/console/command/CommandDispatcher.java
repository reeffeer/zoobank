package org.example.console.command;

import com.google.inject.Inject;

/**
 * Диспетчер: выбирает команду через фабрику и передаёт в исполнитель.
 */
public class CommandDispatcher {
    private final CommandFactory commandFactory;
    private final CommandExecutor executor;

    @Inject
    public CommandDispatcher(CommandFactory commandFactory, CommandExecutor executor) {
        this.commandFactory = commandFactory;
        this.executor = executor;
    }

    public void dispatch(CommandContext context, CommandRequest request) throws Exception {
        Command command = commandFactory.create(request.action());
        executor.execute(command, context, request);
    }
}

