package design_patterns_lab.commands;

public class DeleteBookCommand implements Command<Boolean> {
    private final CommandContext context;
    private final int id;

    public DeleteBookCommand(CommandContext context, int id) {
        this.context = context;
        this.id = id;
    }

    @Override
    public Boolean execute() {
        if (!context.getBooksRepository().existsById(id)) {
            return false;
        }
        context.getBooksRepository().deleteById(id);
        return true;
    }
}