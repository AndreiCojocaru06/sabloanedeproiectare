package ro.uvt.travel.models;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ro.uvt.travel.visitors.Visitor;

@Entity
@DiscriminatorValue("NOTE")
@Getter
@Setter
@NoArgsConstructor
public class Note extends StopDetail {

    @Column(length = 1000)
    private String content;

    public Note(String content) {
        this.content = content;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
