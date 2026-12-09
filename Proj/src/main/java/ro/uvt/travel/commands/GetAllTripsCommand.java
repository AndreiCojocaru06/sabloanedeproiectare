package ro.uvt.travel.commands;

import ro.uvt.travel.models.Trip;

import java.util.List;

public class GetAllTripsCommand implements Command<List<Trip>> {

    private final CommandContext ctx;

    public GetAllTripsCommand(CommandContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public List<Trip> execute() {
        return ctx.getTrips().findAll();
    }
}
