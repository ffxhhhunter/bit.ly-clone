package ly.bit.clone.logging.dto.business;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.Instant;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BusinessLogDto {
    @JsonProperty("service_name")
    private String serviceName;

    @JsonProperty("action")
    private String action;

    @JsonProperty("user_id")
    private Long userId;

    @JsonProperty("correlation_id")
    private String correlationId;

    @JsonProperty("timestamp")
    private Instant timestamp;
}
