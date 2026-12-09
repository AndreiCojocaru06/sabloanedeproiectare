package ro.uvt.travel.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ro.uvt.travel.models.Stop;

@Repository
public interface StopsRepository extends JpaRepository<Stop, Long> {
}
