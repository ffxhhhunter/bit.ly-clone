package ly.bit.clone.user.web.mapper;

import ly.bit.clone.user.web.dto.UserResponse;
import ly.bit.clone.user.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(source = "userStatusEntity.value", target = "status")
    UserResponse toResponse(User user);
}
