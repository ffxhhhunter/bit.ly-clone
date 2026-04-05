package ly.bit.clone.logging.dto.technical;

import ly.bit.clone.logging.dto.LogLevel;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.Instant;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TechnicalLogDto {
    @JsonProperty("level")
    private LogLevel level;

    @JsonProperty("service_name")
    private String serviceName;

    @JsonProperty("cause")
    private String cause;

    @JsonProperty("message")
    private String message;

    @JsonProperty("stacktrace")
    private String stacktrace;

    @JsonProperty("correlation_id")
    private String correlationId;

    @JsonProperty("timestamp")
    private Instant timestamp;
}
