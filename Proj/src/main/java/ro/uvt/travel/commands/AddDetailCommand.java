package ro.uvt.travel.commands;

import ro.uvt.travel.models.Stop;
import ro.uvt.travel.models.StopDetail;

/** Adds a Note, Photo, Expense or Duration to a stop. */
public class AddDetailCommand implements Command<StopDetail> {

    private final CommandContext ctx;
    private final Long stopId;
    private final StopDetail detail;

    public AddDetailCommand(CommandContext ctx, Long stopId, StopDetail detail) {
        this.ctx = ctx;
        this.stopId = stopId;
        this.detail = detail;
    }

    @Override
    public StopDetail execute() {
        Stop stop = ctx.stop(stopId);
        stop.add(detail);
        ctx.getStops().save(stop);   // cascade persists the new detail
        return detail;
    }
}
