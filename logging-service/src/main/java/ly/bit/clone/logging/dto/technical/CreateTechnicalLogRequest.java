package ly.bit.clone.logging.dto.technical;

import ly.bit.clone.logging.dto.LogLevel;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateTechnicalLogRequest {
    @NotNull(message = "Level is required")
    @JsonProperty("level")
    private LogLevel level;

    @Size(max = 64, message = "Service name must not be more than 64 symbols")
    @NotBlank(message = "Service name is required")
    @JsonProperty("service_name")
    private String serviceName;

    @NotBlank(message = "Cause is required")
    @JsonProperty("cause")
    private String cause;

    @NotBlank(message = "Message is required")
    @JsonProperty("message")
    private String message;

    @Size(max = 500, message = "Stacktrace must not be more than 500 symbols")
    @NotBlank(message = "Stacktrace is required")
    @JsonProperty("stacktrace")
    private String stacktrace;

    @Size(max = 64, message = "Correlation id must not be more than 64 symbols")
    @NotBlank(message = "Correlation id is required")
    @JsonProperty("correlation_id")
    private String correlationId;
}
