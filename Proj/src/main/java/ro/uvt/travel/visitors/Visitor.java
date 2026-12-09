package ro.uvt.travel.visitors;

import ro.uvt.travel.models.*;

/** Visitor pattern: one visit method per type of element in the tree. */
public interface Visitor {
    void visit(Trip trip);
    void visit(Day day);
    void visit(Stop stop);
    void visit(Note note);
    void visit(Photo photo);
    void visit(Expense expense);
    void visit(Duration duration);
}
