package ly.bit.clone.auth.core.infrastructure.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;

public record LoginUserRequest(
        @NotBlank(message = "Username is required")
        @JsonProperty("username")
        String username,

        @NotBlank(message = "Password is required")
        @JsonProperty("password")
        String password
) {
}
