package ro.uvt.travel.visitors;

import org.junit.jupiter.api.Test;
import ro.uvt.travel.models.*;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SummaryVisitorTest {

    @Test
    void computesCountsAndTotals() {
        Trip trip = new Trip("Rome 2027", "Italy", LocalDate.of(2027, 5, 1), LocalDate.of(2027, 5, 3));
        Day day = new Day(1, LocalDate.of(2027, 5, 1));
        Stop colosseum = new Stop("Colosseum", "Rome");
        colosseum.add(new Note("Buy tickets online"));
        colosseum.add(new Photo("http://example.com/a.jpg", "Arena"));
        colosseum.add(new Expense(20.0, "tickets"));
        colosseum.add(new Duration(90));
        Stop pizza = new Stop("Pizzeria", "Trastevere");
        pizza.add(new Expense(15.5, "food"));
        day.add(colosseum);
        day.add(pizza);
        trip.add(day);

        SummaryVisitor visitor = new SummaryVisitor();
        trip.accept(visitor);
        TripSummary s = visitor.getSummary();

        assertEquals(1, s.days());
        assertEquals(2, s.stops());
        assertEquals(1, s.notes());
        assertEquals(1, s.photos());
        assertEquals(35.5, s.totalCost(), 0.001);
        assertEquals(90, s.totalMinutes());
        assertEquals("Colosseum", s.mostExpensiveStop());
    }
}
