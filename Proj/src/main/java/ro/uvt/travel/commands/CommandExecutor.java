package ro.uvt.travel.commands;

/** Invoker: decides how a command is run (here: synchronously, inside a transaction). */
public interface CommandExecutor {
    <T> T execute(Command<T> command);
}
