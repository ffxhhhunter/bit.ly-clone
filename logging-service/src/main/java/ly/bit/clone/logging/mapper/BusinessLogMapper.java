package ly.bit.clone.logging.mapper;

import ly.bit.clone.logging.dto.business.BusinessLogDto;
import ly.bit.clone.logging.dto.business.CreateBusinessLogRequest;
import ly.bit.clone.logging.entity.BusinessLog;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BusinessLogMapper {
    BusinessLog toEntity(CreateBusinessLogRequest createBusinessLogRequest);
    BusinessLogDto toDto(BusinessLog businessLog);
    List<BusinessLogDto> toDtoList(List<BusinessLog> businessLogs);
}
