package ly.bit.clone.link.grpc.client;

import lombok.RequiredArgsConstructor;
import ly.bit.clone.link.external.client.ExternalUserServiceClient;
import ly.bit.clone.link.grpc.Cfg;
import ly.bit.clone.link.grpc.UserServiceGrpc;
import ly.bit.clone.link.external.dto.UserDto;
import ly.bit.clone.link.grpc.mapper.GrpcUserMapper;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class GrpcExternalUserServiceClient implements ExternalUserServiceClient {
    @GrpcClient("userService")
    private final UserServiceGrpc.UserServiceBlockingStub userServiceBlockingStub;

    private final GrpcUserMapper grpcUserMapper;

    @Override
    public UserDto getUserById(UUID userId) {
        Cfg.GetByIdRequest getByIdRequest = Cfg.GetByIdRequest.newBuilder().setUserId(userId.toString()).build();
        Cfg.UserResponse userResponse = userServiceBlockingStub.getById(getByIdRequest);
        return grpcUserMapper.toDto(userResponse);
        return null;
    }
}
