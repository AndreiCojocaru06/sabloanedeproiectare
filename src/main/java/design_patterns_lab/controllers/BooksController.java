package design_patterns_lab.controllers;

import design_patterns_lab.commands.*;
import design_patterns_lab.models.Book;
import design_patterns_lab.observer.AllBooksSubject;
import design_patterns_lab.persistence.CrudRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class BooksController {
    private final CrudRepository<Book, Integer> booksRepository;
    private final SynchronousCommandExecutor syncExecutor;
    private final AsynchronousCommandExecutor asyncExecutor;
    private final AllBooksSubject allBooksSubject;

    @Autowired
    public BooksController(CrudRepository<Book, Integer> booksRepository,
                           SynchronousCommandExecutor syncExecutor,
                           AsynchronousCommandExecutor asyncExecutor,
                           AllBooksSubject allBooksSubject) {
        this.booksRepository = booksRepository;
        this.syncExecutor = syncExecutor;
        this.asyncExecutor = asyncExecutor;
        this.allBooksSubject = allBooksSubject;
    }

    @GetMapping("/books")
    public List<Book> getAllBooks() {
        CommandContext context = new CommandContext(booksRepository);
        Command<List<Book>> command = new GetAllBooksCommand(context);
        return syncExecutor.executeCommand(command);
    }

    @GetMapping("/books/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable int id) {
        CommandContext context = new CommandContext(booksRepository);
        Command<Book> command = new GetBookByIdCommand(context, id);
        Book book = syncExecutor.executeCommand(command);
        if (book == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(book);
    }

    @PostMapping("/books")
    public String createBook(@RequestBody Map<String, String> payload) {
        String title = payload.getOrDefault("title", "Untitled Book");
        Book book = new Book(title);
        CommandContext context = new CommandContext(booksRepository);
        Command<Book> command = new CreateBookCommand(context, book);

        Book savedBook = syncExecutor.executeCommand(command);
        allBooksSubject.add(savedBook);
        return "Book saved [" + savedBook.getId() + "] " + savedBook.getTitle();
    }

    @GetMapping("/books/requests/{requestId}")
    public ResponseEntity<?> getRequestStatus(@PathVariable String requestId) {
        String status = asyncExecutor.getStatus(requestId);
        if ("NOT_FOUND".equals(status)) {
            return ResponseEntity.notFound().build();
        }
        Object result = asyncExecutor.getResult(requestId);
        return ResponseEntity.ok(Map.of(
                "requestId", requestId,
                "status", status,
                "result", result != null ? result : "Pending"
        ));
    }

    @PutMapping("/books/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable int id, @RequestBody Map<String, String> payload) {
        String title = payload.getOrDefault("title", "Updated Book");
        Book book = new Book(title);
        CommandContext context = new CommandContext(booksRepository);
        Command<Book> command = new UpdateBookCommand(context, id, book);
        Book updated = syncExecutor.executeCommand(command);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping({"/books/{id}", "/book/{id}"})
    public ResponseEntity<Void> deleteBook(@PathVariable int id) {
        CommandContext context = new CommandContext(booksRepository);
        Command<Boolean> command = new DeleteBookCommand(context, id);
        boolean deleted = syncExecutor.executeCommand(command);
        if (!deleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}