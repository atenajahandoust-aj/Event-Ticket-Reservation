package ir.ticketreservation.exception;

public class EventNotFoundException extends BusinessException {
    public EventNotFoundException(String s) {
        super("Event not found");
    }
}
