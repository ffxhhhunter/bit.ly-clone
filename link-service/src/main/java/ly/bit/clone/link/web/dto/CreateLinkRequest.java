package ly.bit.clone.link.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

import java.util.UUID;

public record CreateLinkRequest(
        @NotNull(message = "Owner id is required")
        @JsonProperty("owner_id")
        UUID ownerId,

        @Length(min = 12, max = 200, message = "Original link must be from 12 to 200 symbols long")
        @NotBlank(message = "Original link is required")
        @JsonProperty("original_link")
        String originalLink
) {
}
