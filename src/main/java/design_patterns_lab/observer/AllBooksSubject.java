package design_patterns_lab.observer;

import design_patterns_lab.models.Book;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class AllBooksSubject implements Subject {
    private final List<Observer> observerCollection = new CopyOnWriteArrayList<>();

    @Override
    public void attach(Observer observer) {
        observerCollection.add(observer);
    }

    @Override
    public void detach(Observer observer) {
        observerCollection.remove(observer);
    }

    @Override
    public void notifyObservers(Book book) {
        for (Observer observer : observerCollection) {
            observer.update(book);
        }
    }

    public void add(Book book) {
        notifyObservers(book);
    }
}