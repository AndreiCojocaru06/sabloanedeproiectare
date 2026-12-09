package ro.uvt.travel.commands;

import ro.uvt.travel.models.Day;
import ro.uvt.travel.models.Stop;

public class AddStopCommand implements Command<Stop> {

    private final CommandContext ctx;
    private final Long dayId;
    private final String name, location;

    public AddStopCommand(CommandContext ctx, Long dayId, String name, String location) {
        this.ctx = ctx;
        this.dayId = dayId;
        this.name = name;
        this.location = location;
    }

    @Override
    public Stop execute() {
        Day day = ctx.day(dayId);
        Stop stop = ctx.getStops().save(new Stop(name, location));
        day.add(stop);
        ctx.getDays().save(day);
        return stop;
    }
}
