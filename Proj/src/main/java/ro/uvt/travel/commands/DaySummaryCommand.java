package ro.uvt.travel.commands;

import ro.uvt.travel.visitors.SummaryVisitor;
import ro.uvt.travel.visitors.TripSummary;

public class DaySummaryCommand implements Command<TripSummary> {

    private final CommandContext ctx;
    private final Long dayId;

    public DaySummaryCommand(CommandContext ctx, Long dayId) {
        this.ctx = ctx;
        this.dayId = dayId;
    }

    @Override
    public TripSummary execute() {
        SummaryVisitor visitor = new SummaryVisitor();
        ctx.day(dayId).accept(visitor);
        return visitor.getSummary();
    }
}
