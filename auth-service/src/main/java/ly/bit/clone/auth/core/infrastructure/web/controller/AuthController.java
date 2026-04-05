package ly.bit.clone.auth.core.infrastructure.web.controller;

import ly.bit.clone.auth.core.infrastructure.web.dto.JwtAuthDto;
import ly.bit.clone.auth.core.infrastructure.web.dto.LoginUserRequest;
import ly.bit.clone.auth.core.infrastructure.web.dto.LoginUserResponse;
import ly.bit.clone.auth.core.infrastructure.web.dto.RegisterUserRequest;
import ly.bit.clone.auth.core.application.use_case.LoginUserUseCase;
import ly.bit.clone.auth.core.application.use_case.RegisterUserUseCase;
import ly.bit.clone.auth.core.application.security.jwt.JwtService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final RegisterUserUseCase registerUserUseCase;
    private final LoginUserUseCase loginUserUseCase;
    private final JwtService jwtService;

    @PostMapping("/register")
    public ResponseEntity<Void> register(@Valid @RequestBody RegisterUserRequest registerUserRequest) {
        registerUserUseCase.execute(registerUserRequest);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/login")
    public ResponseEntity<LoginUserResponse> login(@Valid @RequestBody LoginUserRequest loginUserRequest) {
        LoginUserResponse loginUserResponse = loginUserUseCase.execute(loginUserRequest);
        return ResponseEntity.ok(loginUserResponse);
    }

    @PostMapping("/authorize")
    public ResponseEntity<JwtAuthDto> authorize(@Valid @RequestBody JwtAuthDto jwtAuthDtoRequest) {
        JwtAuthDto jwtAuthDtoResponse = jwtService.authorize(jwtAuthDtoRequest);
        return ResponseEntity.ok(jwtAuthDtoResponse);
    }
}
