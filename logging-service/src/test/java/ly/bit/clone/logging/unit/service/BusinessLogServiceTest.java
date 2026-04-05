package ly.bit.clone.logging.unit.service;

import ly.bit.clone.logging.dto.SearchMode;
import ly.bit.clone.logging.dto.business.BusinessLogDto;
import ly.bit.clone.logging.dto.business.CreateBusinessLogRequest;
import ly.bit.clone.logging.entity.BusinessLog;
import ly.bit.clone.logging.exception.SearchParametersInvalidException;
import ly.bit.clone.logging.mapper.BusinessLogMapper;
import ly.bit.clone.logging.repository.BusinessLogRepository;
import ly.bit.clone.logging.service.BusinessLogService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.time.Instant;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(SpringExtension.class)
class BusinessLogServiceTest {
    @InjectMocks
    private BusinessLogService businessLogService;

    @Mock
    private BusinessLogRepository businessLogRepository;

    @Mock
    private BusinessLogMapper businessLogMapper;

    @Test
    void create_shouldMapSaveAndReturnDtoWithSavedOperationOrder() {
        CreateBusinessLogRequest createLogRequest = new CreateBusinessLogRequest();

        BusinessLog entity = new BusinessLog();
        BusinessLog savedEntity = new BusinessLog();
        BusinessLogDto expectedDto = new BusinessLogDto();

        when(businessLogMapper.toEntity(createLogRequest)).thenReturn(entity);
        when(businessLogRepository.save(entity)).thenReturn(savedEntity);
        when(businessLogMapper.toDto(savedEntity)).thenReturn(expectedDto);

        BusinessLogDto resultedDto = businessLogService.create(createLogRequest);

        verify(businessLogMapper).toEntity(createLogRequest);
        verify(businessLogRepository).save(entity);
        verify(businessLogMapper).toDto(savedEntity);

        verifyNoMoreInteractions(
                businessLogMapper,
                businessLogRepository
        );

        assertEquals(expectedDto, resultedDto);
    }

    @Test
    void create_whenMapperReturnsNull_shouldThrowException() {
        CreateBusinessLogRequest createLogRequest = new CreateBusinessLogRequest();
        BusinessLog entity = null;

        when(businessLogMapper.toEntity(createLogRequest)).thenReturn(entity);
        when(businessLogRepository.save(entity)).thenThrow(IllegalArgumentException.class);

        assertThrows(IllegalArgumentException.class, () -> businessLogService.create(createLogRequest));
    }

    static Stream<Arguments> getTestDataForGetMethod() {
        return Stream.of(
                Arguments.of(SearchMode.SOFT, List.of(), List.of(), "320f32fewoicne", Instant.now(), Instant.now()),
                Arguments.of(SearchMode.STRICT, List.of(), List.of(), "c290djifpnwo", Instant.now(), Instant.now())
        );
    }

    @ParameterizedTest
    @MethodSource("getTestDataForGetMethod")
    void get_shouldReturnBusinessLogDtoList(SearchMode searchMode,
                                            List<String> serviceNames,
                                            List<Long> userIds,
                                            String correlationId,
                                            Instant fromDate,
                                            Instant toDate) {
        List<BusinessLog> businessLogs = List.of();
        List<BusinessLogDto> expectedLogDtoList = List.of();

        when(businessLogRepository.findAll(any(Specification.class))).thenReturn(businessLogs);
        when(businessLogMapper.toDtoList(businessLogs)).thenReturn(expectedLogDtoList);

        List<BusinessLogDto> resultedBusinessLogDtoList = businessLogService.get(
                searchMode, serviceNames, userIds, correlationId, fromDate, toDate
        );

        verify(businessLogRepository).findAll(any(Specification.class));
        verify(businessLogMapper).toDtoList(businessLogs);

        verifyNoMoreInteractions(
                businessLogRepository,
                businessLogMapper
        );

        assertEquals(expectedLogDtoList, resultedBusinessLogDtoList);
    }

    static Stream<Arguments> getInvalidSearchParameters() {
        return Stream.of(
                Arguments.of(List.of(), List.of(), "", null, null),
                Arguments.of(null, null, null, null, null)
        );
    }

    @ParameterizedTest
    @MethodSource("getInvalidSearchParameters")
    void get_whenInvalidSearchParametersSpecified_shouldThrowException(List<String> serviceNames,
                                                                       List<Long> userIds,
                                                                       String correlationId,
                                                                       Instant fromDate,
                                                                       Instant toDate) {

        assertThrows(SearchParametersInvalidException.class,
                () -> businessLogService.get(SearchMode.STRICT, serviceNames, userIds, correlationId, fromDate, toDate));
    }
}
