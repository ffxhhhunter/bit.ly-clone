package ly.bit.clone.auth.core.application.util;

import org.springframework.stereotype.Component;

import java.util.concurrent.ThreadLocalRandom;

@Component
public class EmailCodeGenerator {
    private static final String CHARS = "1234567890";
    private static final int EMAIL_CODE_LENGTH = 10;

    public String generateEmailCode() {
        StringBuilder emailCode = new StringBuilder();

        for (int i = 0; i < EMAIL_CODE_LENGTH; i++) {
            emailCode.append(getRandomChar());
        }

        return emailCode.toString();
    }

    private char getRandomChar() {
        int index = ThreadLocalRandom.current().nextInt(0, EMAIL_CODE_LENGTH);
        return CHARS.charAt(index);
    }
}
