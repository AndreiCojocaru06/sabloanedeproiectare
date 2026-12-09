package ro.uvt.travel.commands;

import ro.uvt.travel.models.Trip;

import java.time.LocalDate;

public class AddTripCommand implements Command<Trip> {

    private final CommandContext ctx;
    private final String title, destination;
    private final LocalDate startDate, endDate;

    public AddTripCommand(CommandContext ctx, String title, String destination, LocalDate startDate, LocalDate endDate) {
        this.ctx = ctx;
        this.title = title;
        this.destination = destination;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    @Override
    public Trip execute() {
        return ctx.getTrips().save(new Trip(title, destination, startDate, endDate));
    }
}
