package ly.bit.clone.auth.update_process.application.exception;

public class UpdateProcessNotFoundException extends RuntimeException {
    public UpdateProcessNotFoundException() {
        super("Update process not found");
    }
}
