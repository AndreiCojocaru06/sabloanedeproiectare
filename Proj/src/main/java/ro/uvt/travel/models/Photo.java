package ro.uvt.travel.models;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ro.uvt.travel.visitors.Visitor;

@Entity
@DiscriminatorValue("PHOTO")
@Getter
@Setter
@NoArgsConstructor
public class Photo extends StopDetail {

    @Column(length = 1000)
    private String url;
    private String caption;

    public Photo(String url, String caption) {
        this.url = url;
        this.caption = caption;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
