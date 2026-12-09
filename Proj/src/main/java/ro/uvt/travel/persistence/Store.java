package ro.uvt.travel.persistence;

import java.util.List;
import java.util.Optional;

/** Data-access abstraction used by the upper layers (target interface of the Adapter). */
public interface Store<T> {
    T save(T entity);
    List<T> findAll();
    Optional<T> findById(Long id);
    void deleteById(Long id);
}
