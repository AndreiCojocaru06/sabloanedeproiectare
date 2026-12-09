package ro.uvt.travel.controllers;

import org.springframework.web.bind.annotation.*;
import ro.uvt.travel.commands.*;
import ro.uvt.travel.models.*;
import ro.uvt.travel.observers.TripEvent;
import ro.uvt.travel.observers.TripEventsSubject;

import java.time.LocalDate;

/** "ADD" operations (plus delete). Each endpoint builds a command and hands it to the executor. */
@RestController
public class TripsController {

    public record NewTripRequest(String title, String destination, LocalDate startDate, LocalDate endDate) {}
    public record NewDayRequest(LocalDate date) {}
    public record NewStopRequest(String name, String location) {}
    public record NoteRequest(String content) {}
    public record PhotoRequest(String url, String caption) {}
    public record ExpenseRequest(Double amount, String category) {}
    public record DurationRequest(Integer minutes) {}

    private final CommandExecutor executor;
    private final CommandContext ctx;
    private final TripEventsSubject events;

    public TripsController(CommandExecutor executor, CommandContext ctx, TripEventsSubject events) {
        this.executor = executor;
        this.ctx = ctx;
        this.events = events;
    }

    @PostMapping("/trips")
    public Trip addTrip(@RequestBody NewTripRequest r) {
        Trip trip = executor.execute(new AddTripCommand(ctx, r.title(), r.destination(), r.startDate(), r.endDate()));
        events.notifyObservers(new TripEvent("TRIP_ADDED", "Trip created: " + trip.getTitle()));
        return trip;
    }

    @DeleteMapping("/trips/{id}")
    public void deleteTrip(@PathVariable Long id) {
        executor.execute(new DeleteTripCommand(ctx, id));
        events.notifyObservers(new TripEvent("TRIP_DELETED", "Trip " + id + " deleted"));
    }

    @PostMapping("/trips/{id}/days")
    public Day addDay(@PathVariable Long id, @RequestBody(required = false) NewDayRequest r) {
        Day day = executor.execute(new AddDayCommand(ctx, id, r == null ? null : r.date()));
        events.notifyObservers(new TripEvent("DAY_ADDED", "Day " + day.getDayNumber() + " added"));
        return day;
    }

    @PostMapping("/days/{id}/stops")
    public Stop addStop(@PathVariable Long id, @RequestBody NewStopRequest r) {
        Stop stop = executor.execute(new AddStopCommand(ctx, id, r.name(), r.location()));
        events.notifyObservers(new TripEvent("STOP_ADDED", "Stop added: " + stop.getName()));
        return stop;
    }

    @PostMapping("/stops/{id}/notes")
    public StopDetail addNote(@PathVariable Long id, @RequestBody NoteRequest r) {
        return addDetail(id, new Note(r.content()), "NOTE_ADDED", "Note added");
    }

    @PostMapping("/stops/{id}/photos")
    public StopDetail addPhoto(@PathVariable Long id, @RequestBody PhotoRequest r) {
        return addDetail(id, new Photo(r.url(), r.caption()), "PHOTO_ADDED", "Photo added");
    }

    @PostMapping("/stops/{id}/expenses")
    public StopDetail addExpense(@PathVariable Long id, @RequestBody ExpenseRequest r) {
        return addDetail(id, new Expense(r.amount(), r.category()), "EXPENSE_ADDED", "Expense added: $" + r.amount());
    }

    @PostMapping("/stops/{id}/durations")
    public StopDetail addDuration(@PathVariable Long id, @RequestBody DurationRequest r) {
        return addDetail(id, new Duration(r.minutes()), "DURATION_ADDED", "Duration added: " + r.minutes() + " min");
    }

    private StopDetail addDetail(Long stopId, StopDetail detail, String type, String message) {
        StopDetail saved = executor.execute(new AddDetailCommand(ctx, stopId, detail));
        events.notifyObservers(new TripEvent(type, message));
        return saved;
    }
}
