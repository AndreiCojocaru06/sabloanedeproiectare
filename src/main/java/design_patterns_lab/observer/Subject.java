package design_patterns_lab.observer;

import design_patterns_lab.models.Book;

public interface Subject {
    void attach(Observer observer);
    void detach(Observer observer);
    void notifyObservers(Book book);
}