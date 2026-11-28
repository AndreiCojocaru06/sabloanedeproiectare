package design_patterns_lab.models;

import design_patterns_lab.services.Visitor;

public class Table extends Element {
    private final String title;

    public Table(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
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