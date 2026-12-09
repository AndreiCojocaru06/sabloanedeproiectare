package ro.uvt.travel.strategies;

import org.springframework.stereotype.Component;
import ro.uvt.travel.models.Stop;

import java.util.Comparator;
import java.util.List;

/** Longest stop first. */
@Component("duration")
public class SortByDurationStrategy implements StopSortStrategy {
    @Override
    public List<Stop> sort(List<Stop> stops) {
        return stops.stream()
                .sorted(Comparator.comparingInt(Stop::getTotalMinutes).reversed())
                .toList();
    }
}
