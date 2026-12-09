package ro.uvt.travel.observers;

/** Event pushed to the browser, e.g. type = "STOP_ADDED". */
public record TripEvent(String type, String message) {
}
