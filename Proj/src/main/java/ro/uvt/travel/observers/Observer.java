package ro.uvt.travel.observers;

public interface Observer<T> {
    void update(T event);
}
