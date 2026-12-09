package ro.uvt.travel.strategies;

import org.springframework.stereotype.Component;
import ro.uvt.travel.models.Stop;

import java.util.ArrayList;
import java.util.List;

@Component("order")
public class KeepOrderStrategy implements StopSortStrategy {
    @Override
    public List<Stop> sort(List<Stop> stops) {
        return new ArrayList<>(stops);
    }
}
