package design_patterns_lab.commands;

import design_patterns_lab.models.Book;
import design_patterns_lab.persistence.CrudRepository;

public class CommandContext {
    private final CrudRepository<Book, Integer> booksRepository;

    public CommandContext(CrudRepository<Book, Integer> booksRepository) {
        this.booksRepository = booksRepository;
    }

    public CrudRepository<Book, Integer> getBooksRepository() {
        return booksRepository;
    }
}