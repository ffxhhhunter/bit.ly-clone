package ly.bit.clone.auth.update_process.infrastructure.web.dto;

import ly.bit.clone.auth.update_process.domain.entity.ProcessStep;
import ly.bit.clone.auth.update_process.domain.entity.ProcessType;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CreateUpdateProcessRequest(
        @NotNull(message = "User id is required")
        UUID userId,

        @NotNull(message = "Update process type is required")
        @JsonProperty("process_type")
        ProcessType processType,

        @NotNull(message = "Update process step is required")
        @JsonProperty("process_step")
        ProcessStep processStep
) {
}