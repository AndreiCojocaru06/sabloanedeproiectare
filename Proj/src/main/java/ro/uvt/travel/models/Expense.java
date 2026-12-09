package ro.uvt.travel.models;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ro.uvt.travel.visitors.Visitor;

@Entity
@DiscriminatorValue("EXPENSE")
@Getter
@Setter
@NoArgsConstructor
public class Expense extends StopDetail {

    private Double amount;   // in $
    private String category;

    public Expense(Double amount, String category) {
        this.amount = amount;
        this.category = category;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
