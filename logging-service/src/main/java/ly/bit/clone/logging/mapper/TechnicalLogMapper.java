package ly.bit.clone.logging.mapper;

import ly.bit.clone.logging.dto.technical.CreateTechnicalLogRequest;
import ly.bit.clone.logging.dto.technical.TechnicalLogDto;
import ly.bit.clone.logging.entity.TechnicalLog;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TechnicalLogMapper {
    TechnicalLog toEntity(CreateTechnicalLogRequest createLogRequest);
    TechnicalLogDto toDto(TechnicalLog technicalLog);
    List<TechnicalLogDto> toDtoList(List<TechnicalLog> technicalLogs);
}
