package design_patterns_lab.commands;

public interface Command<T> {
    T execute();
}