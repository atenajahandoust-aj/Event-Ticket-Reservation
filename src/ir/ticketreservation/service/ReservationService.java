//Reservation Rules
//Before creating a reservation:
//• The event must exist.
//• The event must be ACTIVE.
//• The requested number of tickets must not exceed the remaining capacity.
//If all validations pass:
//• Save the reservation.
//• Increase the reservedCount of the corresponding event.
//Cancel Reservation
//When cancelling a reservation:
//• Change the reservation status to CANCELLED.
//• Decrease the reservedCount of the related event.
package ir.ticketreservation.service;

import ir.ticketreservation.enums.EventStatus;
import ir.ticketreservation.enums.ReservationStatus;
import ir.ticketreservation.exception.CapacityExceededException;
import ir.ticketreservation.exception.EventCancelledException;
import ir.ticketreservation.exception.EventNotFoundException;
import ir.ticketreservation.exception.ReservationNotFoundException;
import ir.ticketreservation.model.EventModel;
import ir.ticketreservation.model.ReservationModel;
import ir.ticketreservation.repository.Event;
import ir.ticketreservation.repository.EventRepository;
import ir.ticketreservation.repository.Reservation;

import java.util.List;

public class ReservationService {

    Event event = new Event();
    Reservation reservation = new Reservation();

    public void existReservation(ReservationModel reservationModel) {
        EventModel eventModel = event.findById(reservationModel.getEventId());
        //event must exist
        if (eventModel == null) {
            throw new EventNotFoundException("Event not found");
        }
        //event must be active
        if (eventModel.getStatus() == EventStatus.CANCELLED) {
            throw new EventCancelledException();
        }
        //capacityCheck
        if (eventModel.getReservedCount() + reservationModel.getTicketCount() > eventModel.getCapacity()) {
            throw new CapacityExceededException();
        }
        //saveReservation
        reservationModel.setReservationStatus(ReservationStatus.ACTIVE);
        reservation.save(reservationModel);

        //increase reserve count
        eventModel.setReservedCount(eventModel.getReservedCount() + reservationModel.getTicketCount());
        event.update(eventModel);


    }

    public void cancelReservation(ReservationModel reservationModel) {
        ReservationModel reservationModel1 = reservation.findById(reservationModel.getId());
        if (reservationModel1 == null) {
            throw new ReservationNotFoundException();
        }
        EventModel eventModel = event.findById(reservationModel.getEventId());
        //change reservationStatus
        reservationModel.setReservationStatus(ReservationStatus.CANCELLED);
        reservation.update(reservationModel);

        //decrease reserve count
        eventModel.setReservedCount(eventModel.getReservedCount() - reservationModel.getTicketCount());
        event.update(eventModel);
    }

    public ReservationModel findById(int id) {
        return reservation.findById(id);
    }

    public List<ReservationModel> findAll() {
        return reservation.findAll();
    }


}
