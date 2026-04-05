package ly.bit.clone.user.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record ScheduleUserDeletionRequest(
        @NotNull(message = "User id is required")
        @JsonProperty("user_id")
        UUID userId
) {
}
