package club.model;

public class FreezeLimitException extends Exception {
    public FreezeLimitException(int daysLeft) {
        super("Freeze limit exceeded: only " + daysLeft + " day(s) left");
    }
}
