package ro.uvt.travel.commands;

import ro.uvt.travel.models.Day;
import ro.uvt.travel.models.Trip;

import java.time.LocalDate;

public class AddDayCommand implements Command<Day> {

    private final CommandContext ctx;
    private final Long tripId;
    private final LocalDate date;   // optional

    public AddDayCommand(CommandContext ctx, Long tripId, LocalDate date) {
        this.ctx = ctx;
        this.tripId = tripId;
        this.date = date;
    }

    @Override
    public Day execute() {
        Trip trip = ctx.trip(tripId);
        int number = trip.getDays().size() + 1;
        LocalDate dayDate = date;
        if (dayDate == null && trip.getStartDate() != null) {
            dayDate = trip.getStartDate().plusDays(number - 1);
        }
        Day day = ctx.getDays().save(new Day(number, dayDate));
        trip.add(day);
        ctx.getTrips().save(trip);
        return day;
    }
}
