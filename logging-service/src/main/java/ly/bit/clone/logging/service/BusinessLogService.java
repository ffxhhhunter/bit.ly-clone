package ly.bit.clone.logging.service;

import ly.bit.clone.logging.dto.business.BusinessSearchCriteria;
import ly.bit.clone.logging.dto.SearchMode;
import ly.bit.clone.logging.dto.business.BusinessLogDto;
import ly.bit.clone.logging.dto.business.CreateBusinessLogRequest;
import ly.bit.clone.logging.entity.BusinessLog;
import ly.bit.clone.logging.exception.SearchParametersInvalidException;
import ly.bit.clone.logging.mapper.BusinessLogMapper;
import ly.bit.clone.logging.repository.BusinessLogRepository;
import ly.bit.clone.logging.specification.BusinessSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class BusinessLogService {
    private final BusinessLogRepository businessLogRepository;
    private final BusinessLogMapper businessLogMapper;

    public BusinessLogDto create(CreateBusinessLogRequest createBusinessLogRequest) {
        BusinessLog businessLog = businessLogMapper.toEntity(createBusinessLogRequest);
        BusinessLog savedBusinessLog = businessLogRepository.save(businessLog);
        return businessLogMapper.toDto(savedBusinessLog);
    }

    public List<BusinessLogDto> get(SearchMode searchMode,
                                    List<String> serviceNames,
                                    List<Long> userIds,
                                    String correlationId,
                                    Instant fromDate,
                                    Instant toDate) {
        if (serviceNames == null && userIds == null && correlationId == null && fromDate == null && toDate == null) {
            throw new SearchParametersInvalidException("You should specify at least one search criteria parameter.");
        }

        BusinessSearchCriteria businessSearchCriteria = BusinessSearchCriteria.builder()
                .serviceNames(serviceNames)
                .userIds(userIds)
                .correlationId(correlationId)
                .fromDate(fromDate)
                .toDate(toDate)
                .build();

        List<BusinessLog> businessLogs = businessLogRepository.findAll(
                BusinessSpecification.useSearchMode(searchMode, businessSearchCriteria)
        );

        return businessLogMapper.toDtoList(businessLogs);
    }
}
