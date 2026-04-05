package ly.bit.clone.link.util;

import org.springframework.stereotype.Component;

import java.util.concurrent.ThreadLocalRandom;

@Component
public class ShortedLinkGenerator {
    private static final String CHARSET = "qwertyuiopasdfghjklzxcvbnmQWERTYUIOPASDFGHJKLZXCVBNM1234567890";
    private static final int SHORTED_LINK_CHARS_LIMIT = 5;

    public String generateShortedLink() {
        StringBuilder shortedLink = new StringBuilder();

        for (int i = 0; i < SHORTED_LINK_CHARS_LIMIT; i++) {
            shortedLink.append(getRandomChar());
        }

        return shortedLink.toString();
    }

    private static char getRandomChar() {
        int index = ThreadLocalRandom.current().nextInt(0, CHARSET.length());
        return CHARSET.charAt(index);
    }
}
