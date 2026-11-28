package design_patterns_lab.models;

import design_patterns_lab.services.Visitor;
import jakarta.persistence.Entity;

@Entity
@jakarta.persistence.Table(name = "book_table")
public class Table extends BaseElement {
    private String title;

    public Table() {
    }

    public Table(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public void print() {
        System.out.println("Table with Title: " + title);
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visitTable(this);
    }
}