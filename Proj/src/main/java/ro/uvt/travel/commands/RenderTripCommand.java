package ro.uvt.travel.commands;

import ro.uvt.travel.visitors.RenderTreeVisitor;

/** Renders a trip as text using the RenderTreeVisitor. */
public class RenderTripCommand implements Command<String> {

    private final CommandContext ctx;
    private final Long tripId;

    public RenderTripCommand(CommandContext ctx, Long tripId) {
        this.ctx = ctx;
        this.tripId = tripId;
    }

    @Override
    public String execute() {
        RenderTreeVisitor visitor = new RenderTreeVisitor();
        ctx.trip(tripId).accept(visitor);
        return visitor.getResult();
    }
}
