package ly.bit.clone.auth.core.application.use_case;

import ly.bit.clone.auth.core.infrastructure.grpc.dto.UserResponse;
import ly.bit.clone.auth.core.infrastructure.web.dto.RegisterUserRequest;
import ly.bit.clone.auth.core.domain.entity.UserCredentials;
import ly.bit.clone.auth.core.domain.entity.UserRole;
import ly.bit.clone.auth.core.domain.repository.UserCredentialsRepository;
import ly.bit.clone.auth.core.infrastructure.grpc.client.GrpcUserServiceClient;
import ly.bit.clone.auth.core.application.query_handler.GetUserRoleEntityQueryHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class RegisterUserUseCase {
    private final UserCredentialsRepository userCredentialsRepository;
    private final GetUserRoleEntityQueryHandler getUserRoleEntityQueryHandler;
    private final PasswordEncoder passwordEncoder;
    private final GrpcUserServiceClient grpcUserServiceClient;

    @Transactional
    public void execute(RegisterUserRequest registerUserRequest) {
        UserResponse registeredUserDto = grpcUserServiceClient.register();
        UserCredentials userCredentials = UserCredentials.builder()
                .userId(registeredUserDto.id())
                .username(registerUserRequest.username())
                .email(registerUserRequest.email())
                .password(passwordEncoder.encode(registerUserRequest.password()))
                .userRoleEntities(new HashSet<>(Set.of(getUserRoleEntityQueryHandler.handle(UserRole.ROLE_USER))))
                .build();
        userCredentialsRepository.save(userCredentials);
    }
}
