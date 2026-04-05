package ly.bit.clone.auth.update_process.application.exception;

import ly.bit.clone.auth.update_process.infrastructure.web.dto.ErrorDto;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public class EditRequestRejectedException extends RuntimeException {
    private final HttpStatus httpStatus;
    private final ErrorDto errorDto;
}
