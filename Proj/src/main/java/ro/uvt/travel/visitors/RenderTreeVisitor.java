package ro.uvt.travel.visitors;

import ro.uvt.travel.models.*;

import java.util.Locale;

/** Visitor that renders the whole tree as indented text. */
public class RenderTreeVisitor implements Visitor {

    private final StringBuilder out = new StringBuilder();

    public String getResult() {
        return out.toString();
    }

    private void line(int indent, String text) {
        out.append(" ".repeat(indent)).append(text).append('\n');
    }

    @Override
    public void visit(Trip t) {
        line(0, "TRIP: " + t.getTitle() + " (" + t.getDestination() + ") " + t.getStartDate() + " -> " + t.getEndDate());
    }

    @Override
    public void visit(Day d) {
        line(2, "Day " + d.getDayNumber() + " - " + d.getDayDate());
    }

    @Override
    public void visit(Stop s) {
        line(4, "* " + s.getName() + " @ " + s.getLocation());
    }

    @Override
    public void visit(Note n) {
        line(6, "- note: " + n.getContent());
    }

    @Override
    public void visit(Photo p) {
        line(6, "- photo: " + p.getCaption() + " <" + p.getUrl() + ">");
    }

    @Override
    public void visit(Expense e) {
        line(6, String.format(Locale.US, "- expense: $%.2f (%s)", e.getAmount() == null ? 0.0 : e.getAmount(), e.getCategory()));
    }

    @Override
    public void visit(Duration d) {
        line(6, "- duration: " + d.getMinutes() + " min");
    }
}
