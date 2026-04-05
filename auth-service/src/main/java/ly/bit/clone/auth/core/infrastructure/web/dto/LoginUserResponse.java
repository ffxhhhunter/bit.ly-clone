package ly.bit.clone.auth.core.infrastructure.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record LoginUserResponse(
        @JsonProperty("jwt")
        JwtAuthDto jwtAuthDto
) {
}
