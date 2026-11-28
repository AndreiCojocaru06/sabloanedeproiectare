package design_patterns_lab.services;

import design_patterns_lab.models.Book;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class BooksService {
    private final Map<Integer, Book> books = new HashMap<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);

    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }

    public Book getBookById(int id) {
        return books.get(id);
    }

    public Book createBook(Book book) {
        int id = idGenerator.getAndIncrement();
        books.put(id, book);
        return book;
    }

    public Book updateBook(int id, Book book) {
        if (!books.containsKey(id)) {
            return null;
        }
        books.put(id, book);
        return book;
    }

    public boolean deleteBook(int id) {
        return books.remove(id) != null;
    }
}