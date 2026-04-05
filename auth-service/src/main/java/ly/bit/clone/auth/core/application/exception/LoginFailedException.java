package ly.bit.clone.auth.core.application.exception;

public class LoginFailedException extends RuntimeException {
    public LoginFailedException() {
        super("Username or password is wrong");
    }
}
