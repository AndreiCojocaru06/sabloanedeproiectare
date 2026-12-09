package ro.uvt.travel.observers;

import org.springframework.stereotype.Component;

/** ConcreteSubject: one shared instance (managed by Spring) for the whole application. */
@Component
public class TripEventsSubject extends Subject<TripEvent> {
}
