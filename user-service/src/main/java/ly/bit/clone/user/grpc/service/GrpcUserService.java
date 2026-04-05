package ly.bit.clone.user.grpc.service;

import ly.bit.clone.user.entity.User;
import ly.bit.clone.user.grpc.UserServiceGrpc;
import ly.bit.clone.user.grpc.UserServiceOuterClass;
import ly.bit.clone.user.grpc.mapper.GrpcUserMapper;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import ly.bit.clone.user.service.UserService;
import net.devh.boot.grpc.server.service.GrpcService;

import java.util.UUID;

@GrpcService
@RequiredArgsConstructor
public class GrpcUserService extends UserServiceGrpc.UserServiceImplBase {
    private final UserService userService;
    private final GrpcUserMapper grpcUserMapper;

    @Override
    public void register(UserServiceOuterClass.RegisterUserRequest request, StreamObserver<UserServiceOuterClass.UserResponse> responseObserver) {
        User user = userService.create();
        UserServiceOuterClass.UserResponse userResponse = grpcUserMapper.toDto(user);
        responseObserver.onNext(userResponse);
        responseObserver.onCompleted();
    }

    @Override
    public void getById(UserServiceOuterClass.GetByIdRequest request, StreamObserver<UserServiceOuterClass.UserResponse> responseObserver) {
        User user = userService.getById(UUID.fromString(request.getUserId()));
        UserServiceOuterClass.UserResponse userResponse = grpcUserMapper.toDto(user);
        responseObserver.onNext(userResponse);
        responseObserver.onCompleted();
    }
}
