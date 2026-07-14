package ir.ticketreservation.exception;

public class EventCancelledException extends BusinessException {
    public EventCancelledException() {
        super("Event Cancelled");
    }
}
