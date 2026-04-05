package ly.bit.clone.user.web.dto;

import ly.bit.clone.user.entity.UserStatus;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;
import java.util.UUID;

public record UserResponse(@JsonProperty("id") UUID id,
                           @JsonProperty("is_premium") boolean isPremium,
                           @JsonProperty("status") UserStatus status,
                           @JsonProperty("created_at") Instant createdAt) {
}
