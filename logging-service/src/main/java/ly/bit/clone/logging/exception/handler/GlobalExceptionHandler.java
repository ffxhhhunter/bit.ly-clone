package ly.bit.clone.logging.exception.handler;

import ly.bit.clone.logging.dto.ErrorResponseDto;
import ly.bit.clone.logging.exception.SearchParametersInvalidException;
import ly.bit.clone.logging.exception.StrategyNotImplementedException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationException(MethodArgumentNotValidException e) {
        Map<String, String> errors = new HashMap<>();
        errors.put("error_code", "VALIDATION_ERROR");
        errors.put("message", "Some entered data is invalid.");

        e.getBindingResult().getFieldErrors()
                .forEach(fieldError ->
                        errors.put(fieldError.getField(), fieldError.getDefaultMessage()));

        return ResponseEntity.badRequest()
                .body(errors);
    }

    @ExceptionHandler(StrategyNotImplementedException.class)
    public ResponseEntity<ErrorResponseDto> handleStrategyNotImplemented(StrategyNotImplementedException e) {
        ErrorResponseDto errorResponseDto = ErrorResponseDto.builder()
                .errorCode("STRATEGY_NOT_IMPLEMENTED")
                .message(e.getMessage())
                .build();

        return ResponseEntity
                .status(HttpStatus.NOT_IMPLEMENTED)
                .body(errorResponseDto);
    }

    @ExceptionHandler(SearchParametersInvalidException.class)
    public ResponseEntity<ErrorResponseDto> handleSearchParametersInvalid(SearchParametersInvalidException e) {
        ErrorResponseDto errorResponseDto = ErrorResponseDto.builder()
                .errorCode("SEARCH_PARAMETERS_INVALID")
                .message(e.getMessage())
                .build();

        return ResponseEntity
                .badRequest()
                .body(errorResponseDto);
    }
}
