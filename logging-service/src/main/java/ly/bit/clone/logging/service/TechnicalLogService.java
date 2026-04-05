package ly.bit.clone.logging.service;

import ly.bit.clone.logging.dto.LogLevel;
import ly.bit.clone.logging.dto.SearchMode;
import ly.bit.clone.logging.dto.technical.CreateTechnicalLogRequest;
import ly.bit.clone.logging.dto.technical.TechnicalLogDto;
import ly.bit.clone.logging.dto.technical.TechnicalSearchCriteria;
import ly.bit.clone.logging.entity.TechnicalLog;
import ly.bit.clone.logging.exception.SearchParametersInvalidException;
import ly.bit.clone.logging.mapper.TechnicalLogMapper;
import ly.bit.clone.logging.repository.TechnicalLogRepository;
import ly.bit.clone.logging.specification.TechnicalSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TechnicalLogService {
    private final TechnicalLogRepository technicalLogRepository;
    private final TechnicalLogMapper technicalLogMapper;

    public TechnicalLogDto create(CreateTechnicalLogRequest createLogRequest) {
        TechnicalLog technicalLog = technicalLogMapper.toEntity(createLogRequest);
        TechnicalLog savedTechnicalLog = technicalLogRepository.save(technicalLog);
        return technicalLogMapper.toDto(savedTechnicalLog);
    }

    public List<TechnicalLogDto> get(SearchMode searchMode,
                                     List<LogLevel> levels,
                                     List<String> serviceNames,
                                     String correlationId,
                                     Instant fromDate,
                                     Instant toDate) {
        if (levels == null && serviceNames == null && correlationId == null && fromDate == null && toDate == null) {
            throw new SearchParametersInvalidException("You should specify at least one search criteria parameter.");
        }

        TechnicalSearchCriteria searchCriteria = TechnicalSearchCriteria.builder()
                .levels(levels)
                .serviceNames(serviceNames)
                .correlationId(correlationId)
                .fromDate(fromDate)
                .toDate(toDate)
                .build();

        List<TechnicalLog> technicalLogs = technicalLogRepository.findAll(
                TechnicalSpecification.useSearchMode(searchMode, searchCriteria)
        );
        return technicalLogMapper.toDtoList(technicalLogs);
    }
}
