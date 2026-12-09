package ro.uvt.travel.visitors;

import ro.uvt.travel.models.*;

import java.util.LinkedHashMap;
import java.util.Map;

/** Visitor that computes statistics for a Trip or for a single Day. */
public class SummaryVisitor implements Visitor {

    private int days, stops, notes, photos, totalMinutes;
    private double totalCost;
    private Stop currentStop;
    private final Map<String, Double> costPerStop = new LinkedHashMap<>();

    @Override
    public void visit(Trip trip) {
    }

    @Override
    public void visit(Day day) {
        days++;
    }

    @Override
    public void visit(Stop stop) {
        stops++;
        currentStop = stop;
    }

    @Override
    public void visit(Note note) {
        notes++;
    }

    @Override
    public void visit(Photo photo) {
        photos++;
    }

    @Override
    public void visit(Expense expense) {
        double amount = expense.getAmount() == null ? 0.0 : expense.getAmount();
        totalCost += amount;
        if (currentStop != null) {
            costPerStop.merge(currentStop.getName(), amount, Double::sum);
        }
    }

    @Override
    public void visit(Duration duration) {
        totalMinutes += duration.getMinutes() == null ? 0 : duration.getMinutes();
    }

    public TripSummary getSummary() {
        String mostExpensive = costPerStop.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
        double average = days == 0 ? 0.0 : totalCost / days;
        return new TripSummary(days, stops, notes, photos, round(totalCost), totalMinutes, round(average), mostExpensive);
    }

    private static double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
