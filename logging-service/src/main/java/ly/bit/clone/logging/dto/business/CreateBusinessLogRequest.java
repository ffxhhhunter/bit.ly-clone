package ly.bit.clone.logging.dto.business;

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
public class CreateBusinessLogRequest {
    @Size(max = 64)
    @NotBlank(message = "Service name is required")
    @JsonProperty("service_name")
    private String serviceName;

    @Size(max = 100)
    @NotBlank(message = "Action is required")
    @JsonProperty("action")
    private String action;

    @NotNull(message = "User id is required")
    @JsonProperty("user_id")
    private Long userId;

    @Size(max = 100)
    @NotBlank(message = "Correlation id is required")
    @JsonProperty("correlation_id")
    private String correlationId;
}
