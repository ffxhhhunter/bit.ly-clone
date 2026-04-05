package ly.bit.clone.auth.core.infrastructure.grpc.mapper;

import app.grpc.Cfg;
import ly.bit.clone.auth.core.infrastructure.grpc.dto.UserResponse;
import ly.bit.clone.auth.core.infrastructure.grpc.dto.UserStatus;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class GrpcUserMapper {
    public UserResponse toDto(Cfg.UserResponse userResponse) {
        return new UserResponse(
                UUID.fromString(userResponse.getId()),
                userResponse.getIsPremium(),
                UserStatus.valueOf(userResponse.getStatus()),
                Instant.parse(userResponse.getCreatedAt())
        );
    }
}
