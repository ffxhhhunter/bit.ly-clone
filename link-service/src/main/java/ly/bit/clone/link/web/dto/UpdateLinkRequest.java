package ly.bit.clone.link.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;

public record UpdateLinkRequest(
        @Length(min = 12, max = 200, message = "Original link must be from 12 to 200 symbols long")
        @NotBlank(message = "Original link is required")
        @JsonProperty("original_link")
        String originalLink
) {
}
