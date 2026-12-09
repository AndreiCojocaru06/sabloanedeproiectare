package ro.uvt.travel.commands;

import ro.uvt.travel.visitors.SummaryVisitor;
import ro.uvt.travel.visitors.TripSummary;

public class TripSummaryCommand implements Command<TripSummary> {

    private final CommandContext ctx;
    private final Long tripId;

    public TripSummaryCommand(CommandContext ctx, Long tripId) {
        this.ctx = ctx;
        this.tripId = tripId;
    }

    @Override
    public TripSummary execute() {
        SummaryVisitor visitor = new SummaryVisitor();
        ctx.trip(tripId).accept(visitor);
        return visitor.getSummary();
    }
}
