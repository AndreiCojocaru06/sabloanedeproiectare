package ro.uvt.travel.commands;

/** Command pattern: one business action, independent of how/when it is executed. */
public interface Command<T> {
    T execute();
}
