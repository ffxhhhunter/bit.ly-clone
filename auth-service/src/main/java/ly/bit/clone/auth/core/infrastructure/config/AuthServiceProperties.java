package ly.bit.clone.auth.core.infrastructure.config;

import ly.bit.clone.auth.update_process.domain.entity.ProcessStep;
import ly.bit.clone.auth.update_process.application.use_case.hook.UpdateHookType;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.List;

@Data
@Component
@ConfigurationProperties(prefix = "auth-service")
public class AuthServiceProperties {
    private final Security security;
    private final UpdateCredentials updateCredentials;

    @Data
    public static class Security {
        private final String jwtTokenSecretKey;
        private final Duration jwtTokenExpiration;
        private final Duration refreshTokenExpiration;
    }

    @Data
    public static class UpdateCredentials {
        private final int passwordVerificationAttemptsLimit;
        private final int emailCodeVerificationAttemptsLimit;
        private final Duration expiresAfter;
        private final Duration expiresAfterReachingLimit;
        private final Schedule schedule;
    }

    @Data
    public static class Schedule {
        private final List<Transition> updateEmail;
        private final List<Transition> updatePassword;
    }

    @Data
    public static class Transition {
        private final ProcessStep step;
        private final List<UpdateHookType> hooks;
    }
}
