package ly.bit.clone.user.grpc.client;

import lombok.RequiredArgsConstructor;
import ly.bit.clone.user.external.ExternalAuthServiceClient;
//import ly.bit.clone.user.grpc.AuthServiceGrpc;
//import ly.bit.clone.user.grpc.UserServiceOuterClass;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class GrpcExternalAuthServiceClient implements ExternalAuthServiceClient {
    @GrpcClient("authService")
    private final AuthServiceGrpc.AuthServiceBlockingStub authServiceBlockingStub;

    @Override
    public void deleteUserCredentialsByUserId(UUID userId) {
        UserServiceOuterClass.DeleteUserCredentialsRequest deleteUserCredentialsRequest = UserServiceOuterClass.DeleteUserCredentialsRequest.newBuilder()
                .setUserId(userId.toString())
                .build();
        authServiceBlockingStub.deleteUserCredentials(deleteUserCredentialsRequest);
        }

    @Override
    public void deleteUpdateProcessesByUserId(UUID userId) {
        UserServiceOuterClass.DeleteUpdateProcessesRequest deleteUpdateProcessesRequest = UserServiceOuterClass.DeleteUpdateProcessesRequest.newBuilder()
                .setUserId(userId.toString())
                .build();
        authServiceBlockingStub.deleteUpdateProcesses(deleteUpdateProcessesRequest);
    }
}
