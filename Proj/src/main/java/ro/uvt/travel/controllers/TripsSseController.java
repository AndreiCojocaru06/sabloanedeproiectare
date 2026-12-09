package ro.uvt.travel.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import ro.uvt.travel.observers.SseObserver;
import ro.uvt.travel.observers.TripEventsSubject;

@RestController
public class TripsSseController {

    private final TripEventsSubject events;

    public TripsSseController(TripEventsSubject events) {
        this.events = events;
    }

    @GetMapping("/trips-sse")
    public SseEmitter subscribe() {
        SseEmitter emitter = new SseEmitter(0L);
        SseObserver observer = new SseObserver(emitter);
        events.attach(observer);
        emitter.onCompletion(() -> events.detach(observer));
        emitter.onTimeout(() -> events.detach(observer));
        emitter.onError(e -> events.detach(observer));
        return emitter;
    }
}
