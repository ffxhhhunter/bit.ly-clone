package ly.bit.clone.link.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;
import java.util.UUID;

public record LinkResponse(@JsonProperty("id") UUID id,
                           @JsonProperty("owner_id") UUID ownerId,
                           @JsonProperty("original_link") String originalLink,
                           @JsonProperty("shorted_link") String shortedLink,
                           @JsonProperty("created_at") Instant createdAt) {
}
