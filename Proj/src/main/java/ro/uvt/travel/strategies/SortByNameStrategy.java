package ro.uvt.travel.strategies;

import org.springframework.stereotype.Component;
import ro.uvt.travel.models.Stop;

import java.util.Comparator;
import java.util.List;

@Component("name")
public class SortByNameStrategy implements StopSortStrategy {
    @Override
    public List<Stop> sort(List<Stop> stops) {
        return stops.stream()
                .sorted(Comparator.comparing(s -> s.getName() == null ? "" : s.getName().toLowerCase()))
                .toList();
    }
}
