package ro.uvt.travel.visitors;

/** Result of the SummaryVisitor. */
public record TripSummary(int days, int stops, int notes, int photos,
                          double totalCost, int totalMinutes,
                          double averageCostPerDay, String mostExpensiveStop) {
}
