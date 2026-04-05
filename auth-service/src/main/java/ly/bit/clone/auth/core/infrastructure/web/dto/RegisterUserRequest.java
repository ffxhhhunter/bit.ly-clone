package ly.bit.clone.auth.core.infrastructure.web.dto;

import ly.bit.clone.auth.core.infrastructure.web.dto.validation.ValidPassword;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;

public record RegisterUserRequest(
        @Length(max = 25, message = "Username cannot be greater than 25 symbols long")
        @NotBlank(message = "Username is required")
        @JsonProperty("username")
        String username,

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        @JsonProperty("email")
        String email,

        @ValidPassword
        @NotBlank(message = "Password is required")
        @JsonProperty("password")
        String password
) {
}
