package ly.bit.clone.user.web.mapper;

import ly.bit.clone.user.web.dto.ScheduledUserDeletionDto;
import ly.bit.clone.user.entity.ScheduledUserDeletion;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ScheduledUserDeletionMapper {
    @Mapping(source = "user.id", target = "userId")
    ScheduledUserDeletionDto toDto(ScheduledUserDeletion scheduledUserDeletion);
}
