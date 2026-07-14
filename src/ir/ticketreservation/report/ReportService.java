package ir.ticketreservation.report;

import ir.ticketreservation.enums.EventStatus;
import ir.ticketreservation.enums.ReservationStatus;
import ir.ticketreservation.model.EventModel;
import ir.ticketreservation.model.ReservationModel;

import java.util.Comparator;
import java.util.List;

public class ReportService {
    public long totalActiveEvents(List<EventModel> events){

        return events.stream()

                .filter(e->e.getStatus()== EventStatus.ACTIVE)

                .count();

    }

    public EventModel mostExpensiveEvent(List<EventModel> events){

        return events.stream()

                .max(Comparator.comparing(EventModel::getTicketPrice))

                .orElse(null);

    }

    public double averageTicketPrice(List<EventModel> events){

        return events.stream()

                .mapToDouble(EventModel::getTicketPrice)

                .average()

                .orElse(0);

    }

    public List<ReservationModel> activeReservations(List<ReservationModel> reservations){

        return reservations.stream()

                .filter(r->r.getReservationStatus()== ReservationStatus.ACTIVE)

                .toList();

    }

    public List<EventModel> fullyBookedEvents(List<EventModel> events){

        return events.stream()

                .filter(e->e.getReservedCount()==e.getCapacity())

                .toList();

    }

}

