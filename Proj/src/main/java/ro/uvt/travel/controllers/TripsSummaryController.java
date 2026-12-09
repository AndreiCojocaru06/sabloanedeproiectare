package ro.uvt.travel.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import ro.uvt.travel.commands.*;
import ro.uvt.travel.visitors.TripSummary;

/** "SUMMARY" operations (statistics computed with the Visitor pattern). */
@RestController
public class TripsSummaryController {

    private final CommandExecutor executor;
    private final CommandContext ctx;

    public TripsSummaryController(CommandExecutor executor, CommandContext ctx) {
        this.executor = executor;
        this.ctx = ctx;
    }

    @GetMapping("/trips/{id}/summary")
    public TripSummary tripSummary(@PathVariable Long id) {
        return executor.execute(new TripSummaryCommand(ctx, id));
    }

    @GetMapping("/days/{id}/summary")
    public TripSummary daySummary(@PathVariable Long id) {
        return executor.execute(new DaySummaryCommand(ctx, id));
    }
}
