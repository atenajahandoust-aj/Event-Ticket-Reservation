package ir.ticketreservation.repository;

import ir.ticketreservation.model.ReservationModel;

public interface ReservationRepository extends GenericRepository<ReservationModel, Integer> {
    void cancel(int id);

}
