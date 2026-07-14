package ir.ticketreservation.exception;

public class InvalidDataException extends RuntimeException {
    public InvalidDataException() {
        super("Invalid data");
    }
}
