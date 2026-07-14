package ir.ticketreservation.exception;

public class CapacityExceededException extends BusinessException {
    public CapacityExceededException() {
        super("Not enough capacity");
    }
}
