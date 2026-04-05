package ly.bit.clone.auth.core.infrastructure.grpc.client;

import app.grpc.Cfg;
import app.grpc.UserServiceGrpc;
import ly.bit.clone.auth.core.infrastructure.grpc.dto.UserResponse;
import ly.bit.clone.auth.core.infrastructure.grpc.mapper.GrpcUserMapper;
import lombok.RequiredArgsConstructor;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GrpcUserServiceClient {
    private final GrpcUserMapper grpcUserMapper;

    @GrpcClient("userService")
    private final UserServiceGrpc.UserServiceBlockingStub userServiceBlockingStub;

    public UserResponse register() {
        Cfg.EmptyRequest emptyRequest = Cfg.EmptyRequest.newBuilder().build();
        Cfg.UserResponse grpcUserResponse = userServiceBlockingStub.register(emptyRequest);
        return grpcUserMapper.toDto(grpcUserResponse);
    }
}
