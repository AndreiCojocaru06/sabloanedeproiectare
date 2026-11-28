package design_patterns_lab.commands;

import org.springframework.stereotype.Component;

@Component
public class SynchronousCommandExecutor implements CommandExecutor {
    @Override
    public <T> T executeCommand(Command<T> command) {
        return command.execute();
    }
}