package ly.bit.clone.auth.update_process.infrastructure.web.dto;

import ly.bit.clone.auth.update_process.domain.entity.ProcessStep;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record EditUpdateProcessRequest(
        @NotNull(message = "User id is required")
        @JsonProperty("userId")
        UUID userId,

        @NotNull(message = "Update process step is required")
        @JsonProperty("process_step")
        ProcessStep processStep,

        @NotNull(message = "Data is required")
        @JsonProperty("data")
        String data //TODO: for every step different data is required
) {
}
