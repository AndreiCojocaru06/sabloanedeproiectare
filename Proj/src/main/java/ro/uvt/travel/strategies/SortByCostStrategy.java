package ro.uvt.travel.strategies;

import org.springframework.stereotype.Component;
import ro.uvt.travel.models.Stop;

import java.util.Comparator;
import java.util.List;

/** Most expensive stop first. */
@Component("cost")
public class SortByCostStrategy implements StopSortStrategy {
    @Override
    public List<Stop> sort(List<Stop> stops) {
        return stops.stream()
                .sorted(Comparator.comparingDouble(Stop::getTotalCost).reversed())
                .toList();
    }
}
