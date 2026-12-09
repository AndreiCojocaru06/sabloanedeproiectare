package ro.uvt.travel.commands;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import ro.uvt.travel.models.Stop;
import ro.uvt.travel.strategies.StopSortStrategy;

import java.util.List;

/** Returns the stops of a day ordered with the chosen Strategy (order | cost | duration | name). */
public class GetDayStopsCommand implements Command<List<Stop>> {

    private final CommandContext ctx;
    private final Long dayId;
    private final String sort;

    public GetDayStopsCommand(CommandContext ctx, Long dayId, String sort) {
        this.ctx = ctx;
        this.dayId = dayId;
        this.sort = sort == null ? "order" : sort;
    }

    @Override
    public List<Stop> execute() {
        StopSortStrategy strategy = ctx.getSortStrategies().get(sort);
        if (strategy == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Unknown sort '" + sort + "'. Use one of " + ctx.getSortStrategies().keySet());
        }
        return strategy.sort(ctx.day(dayId).getStops());
    }
}
