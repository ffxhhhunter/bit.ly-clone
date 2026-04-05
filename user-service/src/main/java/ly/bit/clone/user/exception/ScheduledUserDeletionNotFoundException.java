package ly.bit.clone.user.exception;

public class ScheduledUserDeletionNotFoundException extends RuntimeException {
    public ScheduledUserDeletionNotFoundException() {
        super("Scheduled user deletion not found");
    }
}
