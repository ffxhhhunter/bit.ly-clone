package ly.bit.clone.link.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "link-service")
public class LinkServiceProperties {
    private int premiumLinkCreationThreshold;
}
