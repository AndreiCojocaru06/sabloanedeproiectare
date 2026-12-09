package ro.uvt.travel.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ro.uvt.travel.visitors.Visitor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "stops")
@Getter
@Setter
@NoArgsConstructor
public class Stop extends TripElement {

    private String name;
    private String location;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "stop_id")
    private List<StopDetail> details = new ArrayList<>();

    public Stop(String name, String location) {
        this.name = name;
        this.location = location;
    }

    public void add(StopDetail detail) {
        details.add(detail);
    }

    /** Sum of all expenses of this stop ($). Exposed in JSON as "totalCost". */
    public double getTotalCost() {
        return details.stream()
                .mapToDouble(d -> d instanceof Expense e && e.getAmount() != null ? e.getAmount() : 0.0)
                .sum();
    }

    /** Sum of all durations of this stop (minutes). Exposed in JSON as "totalMinutes". */
    public int getTotalMinutes() {
        return details.stream()
                .mapToInt(d -> d instanceof Duration x && x.getMinutes() != null ? x.getMinutes() : 0)
                .sum();
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
        details.forEach(d -> d.accept(visitor));
    }
}
