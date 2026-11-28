package design_patterns_lab.commands;

import design_patterns_lab.models.Book;

public class UpdateBookCommand implements Command<Book> {
    private final CommandContext context;
    private final int id;
    private final Book book;

    public UpdateBookCommand(CommandContext context, int id, Book book) {
        this.context = context;
        this.id = id;
        this.book = book;
    }

    @Override
    public Book execute() {
        if (!context.getBooksRepository().existsById(id)) {
            return null;
        }
        book.setId(id);
        return context.getBooksRepository().save(book);
    }
}