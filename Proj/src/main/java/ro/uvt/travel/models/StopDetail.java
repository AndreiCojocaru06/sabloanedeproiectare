package ro.uvt.travel.models;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;

/** Leaf of the tree: Note, Photo, Expense or Duration. All stored in one table. */
@Entity
@Table(name = "stop_details")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "detail_type")
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = Note.class, name = "note"),
        @JsonSubTypes.Type(value = Photo.class, name = "photo"),
        @JsonSubTypes.Type(value = Expense.class, name = "expense"),
        @JsonSubTypes.Type(value = Duration.class, name = "duration")
})
public abstract class StopDetail extends TripElement {
}
