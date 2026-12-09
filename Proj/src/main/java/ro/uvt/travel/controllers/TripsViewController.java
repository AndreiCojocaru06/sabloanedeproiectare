package ro.uvt.travel.controllers;

import org.springframework.web.bind.annotation.*;
import ro.uvt.travel.commands.*;
import ro.uvt.travel.models.Stop;
import ro.uvt.travel.models.Trip;

import java.util.List;

/** "VIEW" operations. */
@RestController
public class TripsViewController {

    private final CommandExecutor executor;
    private final CommandContext ctx;

    public TripsViewController(CommandExecutor executor, CommandContext ctx) {
        this.executor = executor;
        this.ctx = ctx;
    }

    @GetMapping("/trips")
    public List<Trip> getTrips() {
        return executor.execute(new GetAllTripsCommand(ctx));
    }

    @GetMapping("/trips/{id}")
    public Trip getTrip(@PathVariable Long id) {
        return executor.execute(new GetTripCommand(ctx, id));
    }

    @GetMapping(value = "/trips/{id}/render", produces = "text/plain;charset=UTF-8")
    public String renderTrip(@PathVariable Long id) {
        return executor.execute(new RenderTripCommand(ctx, id));
    }

    @GetMapping("/days/{id}/stops")
    public List<Stop> getStops(@PathVariable Long id, @RequestParam(required = false) String sort) {
        return executor.execute(new GetDayStopsCommand(ctx, id, sort));
    }
}
