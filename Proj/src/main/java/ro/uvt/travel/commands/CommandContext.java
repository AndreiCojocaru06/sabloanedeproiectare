package ro.uvt.travel.commands;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;
import ro.uvt.travel.models.Day;
import ro.uvt.travel.models.Stop;
import ro.uvt.travel.models.Trip;
import ro.uvt.travel.persistence.Store;
import ro.uvt.travel.strategies.StopSortStrategy;

import java.util.Map;

/** Holds the external dependencies of the commands (injected by Spring). */
@Component
@Getter
public class CommandContext {

    private final Store<Trip> trips;
    private final Store<Day> days;
    private final Store<Stop> stops;
    private final Map<String, StopSortStrategy> sortStrategies;

    public CommandContext(Store<Trip> trips, Store<Day> days, Store<Stop> stops,
                          Map<String, StopSortStrategy> sortStrategies) {
        this.trips = trips;
        this.days = days;
        this.stops = stops;
        this.sortStrategies = sortStrategies;
    }

    public Trip trip(Long id) {
        return trips.findById(id).orElseThrow(() -> notFound("Trip", id));
    }

    public Day day(Long id) {
        return days.findById(id).orElseThrow(() -> notFound("Day", id));
    }

    public Stop stop(Long id) {
        return stops.findById(id).orElseThrow(() -> notFound("Stop", id));
    }

    private ResponseStatusException notFound(String what, Long id) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, what + " " + id + " not found");
    }
}
