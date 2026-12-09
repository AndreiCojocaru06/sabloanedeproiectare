package ro.uvt.travel.models;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ro.uvt.travel.visitors.Visitor;

@Entity
@DiscriminatorValue("DURATION")
@Getter
@Setter
@NoArgsConstructor
public class Duration extends StopDetail {

    private Integer minutes;

    public Duration(Integer minutes) {
        this.minutes = minutes;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
