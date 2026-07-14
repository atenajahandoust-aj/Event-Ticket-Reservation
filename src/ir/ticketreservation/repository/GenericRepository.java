package ir.ticketreservation.repository;

import java.util.List;

public interface GenericRepository<T, I> {
    void save(T t);

    void update(T t);

    void delete(I id);

    T findById(I id);

    List<T> findAll();

}
