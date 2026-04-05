package ly.bit.clone.auth.core.infrastructure.web.exception.handler;

import ly.bit.clone.auth.core.application.exception.AccessDeniedException;
import ly.bit.clone.auth.update_process.application.exception.EditRequestRejectedException;
import ly.bit.clone.auth.core.application.exception.NotImplementedException;
import ly.bit.clone.auth.core.application.exception.UserCredentialsNotFoundException;
import ly.bit.clone.auth.update_process.infrastructure.web.dto.ErrorDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler
    public ResponseEntity<Map<String, String>> handleMethodArgumentNotValid(MethodArgumentNotValidException e) {
        Map<String, String> errors = new HashMap<>();
        e.getBindingResult().getFieldErrors()
                .forEach(fieldError -> errors.put(fieldError.getField(), fieldError.getDefaultMessage()));
        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler
    public ResponseEntity<String> handleUserNotFound(UserCredentialsNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }

    @ExceptionHandler
    public ResponseEntity<String> handleAccessDenied(AccessDeniedException e) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
    }

    @ExceptionHandler
    public ResponseEntity<ErrorDto> handleEditRequestRejected(EditRequestRejectedException e) {
        return ResponseEntity.status(e.getHttpStatus()).body(e.getErrorDto());
    }

    @ExceptionHandler
    public ResponseEntity<String> handleNotImplemented(NotImplementedException e) {
        return ResponseEntity.internalServerError().body(e.getMessage());
    }
}
