package ly.bit.clone.auth.core.application.exception;

public class UserCredentialsNotFoundException extends RuntimeException {
    public UserCredentialsNotFoundException() {
        super("User credentials not found");
    }
}
