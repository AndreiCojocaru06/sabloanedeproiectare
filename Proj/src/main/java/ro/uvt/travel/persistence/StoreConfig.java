package ro.uvt.travel.persistence;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ro.uvt.travel.models.Day;
import ro.uvt.travel.models.Stop;
import ro.uvt.travel.models.Trip;

@Configuration
public class StoreConfig {

    @Bean
    public Store<Trip> tripStore(TripsRepository repository) {
        return new JpaStore<>(repository);
    }

    @Bean
    public Store<Day> dayStore(DaysRepository repository) {
        return new JpaStore<>(repository);
    }

    @Bean
    public Store<Stop> stopStore(StopsRepository repository) {
        return new JpaStore<>(repository);
    }
}
