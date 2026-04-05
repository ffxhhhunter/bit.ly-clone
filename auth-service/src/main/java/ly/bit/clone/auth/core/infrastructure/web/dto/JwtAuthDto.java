package ly.bit.clone.auth.core.infrastructure.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;

public record JwtAuthDto(@NotBlank(message = "Jwt token is required")
                         @JsonProperty("jwt_token")
                         String jwtToken,

                         @NotBlank(message = "Refresh token is required")
                         @JsonProperty("refresh_token")
                         String refreshToken) {
}
