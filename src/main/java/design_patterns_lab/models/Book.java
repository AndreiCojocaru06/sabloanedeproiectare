package design_patterns_lab.models;

import design_patterns_lab.services.Visitor;
import java.util.ArrayList;
import java.util.List;

public class Book extends Section {
    private final List<Author> authors = new ArrayList<>();

    public Book(String title) {
        super(title);
    }

    public void addAuthor(Author author) {
        authors.add(author);
    }

    public void addContent(Element element) {
        add(element);
    }

    public List<Author> getAuthors() {
        return authors;
    }

    @Override
    public void print() {
        System.out.println("Book: " + title);
        System.out.println();
        System.out.println("Authors:");
        for (Author a : authors) {
            a.print();
        }
        System.out.println();
        for (Element e : children) {
            e.print();
        }
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visitBook(this);
        for (Element e : children) {
            e.accept(visitor);
        }
    }
}