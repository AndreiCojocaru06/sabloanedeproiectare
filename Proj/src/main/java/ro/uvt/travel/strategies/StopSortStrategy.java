package ro.uvt.travel.strategies;

import ro.uvt.travel.models.Stop;

import java.util.List;

/** Strategy: different ways of ordering the stops of a day. */
public interface StopSortStrategy {
    List<Stop> sort(List<Stop> stops);
}
