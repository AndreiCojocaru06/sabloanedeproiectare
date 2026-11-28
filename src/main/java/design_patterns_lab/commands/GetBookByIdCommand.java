package design_patterns_lab.commands;

import design_patterns_lab.models.Book;

public class GetBookByIdCommand implements Command<Book> {
    private final CommandContext context;
    private final int id;

    public GetBookByIdCommand(CommandContext context, int id) {
        this.context = context;
        this.id = id;
    }

    @Override
    public Book execute() {
        return context.getBooksRepository().findById(id).orElse(null);
    }
}