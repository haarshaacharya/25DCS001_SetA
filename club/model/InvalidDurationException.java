package club.model;

public class InvalidDurationException extends RuntimeException {
    public InvalidDurationException(int months) {
        super("Invalid duration: " + months + " (allowed 1 to 24)");
    }
}
