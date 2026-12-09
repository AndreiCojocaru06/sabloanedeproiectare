package ro.uvt.travel.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ro.uvt.travel.models.Trip;

@Repository
public interface TripsRepository extends JpaRepository<Trip, Long> {
}
