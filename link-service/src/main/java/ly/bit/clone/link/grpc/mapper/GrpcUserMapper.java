package ly.bit.clone.link.grpc.mapper;

import ly.bit.clone.link.external.dto.UserDto;
import ly.bit.clone.link.external.dto.UserStatus;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class GrpcUserMapper {
    public UserDto toDto(Cfg.UserResponse userResponse) {
        return new UserDto(
                UUID.fromString(userResponse.getId()),
                userResponse.getIsPremium(),
                UserStatus.valueOf(userResponse.getStatus()),
                Instant.parse(userResponse.getCreatedAt())
        );
    }
}
