package ro.uvt.travel.commands;

public class DeleteTripCommand implements Command<Void> {

    private final CommandContext ctx;
    private final Long tripId;

    public DeleteTripCommand(CommandContext ctx, Long tripId) {
        this.ctx = ctx;
        this.tripId = tripId;
    }

    @Override
    public Void execute() {
        ctx.trip(tripId);                    // 404 if it does not exist
        ctx.getTrips().deleteById(tripId);   // cascades to days, stops and details
        return null;
    }
}
