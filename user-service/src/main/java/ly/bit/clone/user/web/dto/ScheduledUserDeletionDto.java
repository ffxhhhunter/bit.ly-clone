package ly.bit.clone.user.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;
import java.util.UUID;

public record ScheduledUserDeletionDto(@JsonProperty("user_id") UUID userId,
                                       @JsonProperty("delete_date") Instant deleteDate) {
}
