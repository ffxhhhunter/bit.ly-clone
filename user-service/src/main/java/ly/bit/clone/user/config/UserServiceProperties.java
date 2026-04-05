package ly.bit.clone.user.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Data
@Component
@ConfigurationProperties(prefix = "user-service")
public class UserServiceProperties {
    private Duration userDeletionSchedule;
}
