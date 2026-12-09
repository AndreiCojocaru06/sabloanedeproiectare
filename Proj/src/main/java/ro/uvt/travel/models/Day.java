package ro.uvt.travel.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ro.uvt.travel.visitors.Visitor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "trip_days")
@Getter
@Setter
@NoArgsConstructor
public class Day extends TripElement {

    private Integer dayNumber;
    private LocalDate dayDate;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "day_id")
    private List<Stop> stops = new ArrayList<>();

    public Day(Integer dayNumber, LocalDate dayDate) {
        this.dayNumber = dayNumber;
        this.dayDate = dayDate;
    }

    public void add(Stop stop) {
        stops.add(stop);
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
        stops.forEach(s -> s.accept(visitor));
    }
}
