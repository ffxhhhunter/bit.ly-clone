package ly.bit.clone.auth.update_process.infrastructure.web.dto;

import ly.bit.clone.auth.update_process.domain.entity.ProcessStep;
import ly.bit.clone.auth.update_process.domain.entity.ProcessType;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorDto(@JsonProperty("id") UUID id,
                       @JsonProperty("type") ProcessType processType,
                       @JsonProperty("step") ProcessStep processStep,
                       @JsonProperty("code") ErrorCode code,
                       @JsonProperty("message") String message,
                       @JsonProperty("attempts_left") Integer attemptsLeft
) {
}
