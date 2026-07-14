package ir.ticketreservation.exception;

public class ReservationNotFoundException extends BusinessException {
    public ReservationNotFoundException() {
        super("reservation not found");
    }
}
