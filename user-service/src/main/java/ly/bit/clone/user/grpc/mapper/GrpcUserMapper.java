package ly.bit.clone.user.grpc.mapper;

import ly.bit.clone.user.entity.User;
import ly.bit.clone.user.grpc.UserServiceOuterClass;
import org.springframework.stereotype.Component;

@Component
public class GrpcUserMapper {
    public UserServiceOuterClass.UserResponse toDto(User user) {
        return UserServiceOuterClass.UserResponse.newBuilder()
                .setId(user.getId().toString())
                .setIsPremium(user.isPremium())
                .setStatus(user.getUserStatusEntity().getValue().name())
                .setCreatedAt(user.getCreatedAt().toString())
                .build();
    }
}
