package ly.bit.clone.auth.core.application.use_case;

import ly.bit.clone.auth.core.infrastructure.web.dto.JwtAuthDto;
import ly.bit.clone.auth.core.infrastructure.web.dto.LoginUserRequest;
import ly.bit.clone.auth.core.infrastructure.web.dto.LoginUserResponse;
import ly.bit.clone.auth.core.domain.entity.UserCredentials;
import ly.bit.clone.auth.core.application.exception.LoginFailedException;
import ly.bit.clone.auth.core.domain.repository.UserCredentialsRepository;
import ly.bit.clone.auth.core.application.security.jwt.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class LoginUserUseCase {
    private final UserCredentialsRepository userCredentialsRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Transactional
    public LoginUserResponse execute(LoginUserRequest loginUserRequest) {
        UserCredentials userCredentials = getByLoginRequest(loginUserRequest);
        JwtAuthDto jwtAuthDto = jwtService.createJwtAuthDto(userCredentials.getUsername());
        return new LoginUserResponse(jwtAuthDto);
    }

    private UserCredentials getByLoginRequest(LoginUserRequest loginUserRequest) {
        return userCredentialsRepository.findByUsername(loginUserRequest.username())
                .filter(userCredentials -> passwordEncoder.matches(
                        loginUserRequest.password(), userCredentials.getPassword()))
                .orElseThrow(LoginFailedException::new);
    }
}
