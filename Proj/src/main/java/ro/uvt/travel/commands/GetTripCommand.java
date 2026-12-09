package ro.uvt.travel.commands;

import ro.uvt.travel.models.Trip;

public class GetTripCommand implements Command<Trip> {

    private final CommandContext ctx;
    private final Long tripId;

    public GetTripCommand(CommandContext ctx, Long tripId) {
        this.ctx = ctx;
        this.tripId = tripId;
    }

    @Override
    public Trip execute() {
        return ctx.trip(tripId);
    }
}
