package design_patterns_lab.observer;

import design_patterns_lab.models.Book;

public interface Observer {
    void update(Book book);
}