package ro.uvt.travel.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ro.uvt.travel.models.Day;

@Repository
public interface DaysRepository extends JpaRepository<Day, Long> {
}
