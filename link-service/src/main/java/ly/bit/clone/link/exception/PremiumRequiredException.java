package ly.bit.clone.link.exception;

public class PremiumRequiredException extends RuntimeException {
    public PremiumRequiredException() {
        super("Premium required");
    }
}
