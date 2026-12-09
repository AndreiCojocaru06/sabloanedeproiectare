package ro.uvt.travel.observers;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Subject<T> {

    private final List<Observer<T>> observers = new CopyOnWriteArrayList<>();

    public void attach(Observer<T> observer) {
        observers.add(observer);
    }

    public void detach(Observer<T> observer) {
        observers.remove(observer);
    }

    public void notifyObservers(T event) {
        for (Observer<T> observer : observers) {
            try {
                observer.update(event);
            } catch (Exception e) {
                // the client is gone (closed browser tab): stop notifying it
                observers.remove(observer);
            }
        }
    }
}
