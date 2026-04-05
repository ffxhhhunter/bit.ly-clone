package ly.bit.clone.logging.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ErrorResponseDto {
    @JsonProperty("error_code")
    private String errorCode;

    @JsonProperty("message")
    private String message;
}
