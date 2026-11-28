package design_patterns_lab.commands;

public interface CommandExecutor {
    <T> T executeCommand(Command<T> command);
}