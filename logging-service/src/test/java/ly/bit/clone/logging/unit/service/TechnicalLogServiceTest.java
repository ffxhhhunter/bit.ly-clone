package ly.bit.clone.logging.unit.service;

import ly.bit.clone.logging.dto.LogLevel;
import ly.bit.clone.logging.dto.SearchMode;
import ly.bit.clone.logging.dto.technical.CreateTechnicalLogRequest;
import ly.bit.clone.logging.dto.technical.TechnicalLogDto;
import ly.bit.clone.logging.entity.TechnicalLog;
import ly.bit.clone.logging.exception.SearchParametersInvalidException;
import ly.bit.clone.logging.mapper.TechnicalLogMapper;
import ly.bit.clone.logging.repository.TechnicalLogRepository;
import ly.bit.clone.logging.service.TechnicalLogService;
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
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(SpringExtension.class)
class TechnicalLogServiceTest {
    @InjectMocks
    private TechnicalLogService technicalLogService;

    @Mock
    private TechnicalLogRepository technicalLogRepository;

    @Mock
    private TechnicalLogMapper technicalLogMapper;

    @Test
    void create_shouldMapSaveAndReturnDtoWithSavedOperationOrder() {
        CreateTechnicalLogRequest createLogRequest = new CreateTechnicalLogRequest();

        TechnicalLog entity = new TechnicalLog();
        TechnicalLog savedEntity = new TechnicalLog();
        TechnicalLogDto expectedDto = new TechnicalLogDto();

        when(technicalLogMapper.toEntity(createLogRequest)).thenReturn(entity);
        when(technicalLogRepository.save(entity)).thenReturn(savedEntity);
        when(technicalLogMapper.toDto(savedEntity)).thenReturn(expectedDto);

        TechnicalLogDto resultedDto = technicalLogService.create(createLogRequest);

        verify(technicalLogMapper).toEntity(createLogRequest);
        verify(technicalLogRepository).save(entity);
        verify(technicalLogMapper).toDto(savedEntity);

        verifyNoMoreInteractions(
                technicalLogMapper,
                technicalLogRepository
        );

        assertEquals(expectedDto, resultedDto);
    }

    @Test
    void create_whenMapperReturnsNull_shouldThrowException() {
        CreateTechnicalLogRequest createLogRequest = new CreateTechnicalLogRequest();
        TechnicalLog entity = null;

        when(technicalLogMapper.toEntity(createLogRequest)).thenReturn(entity);
        when(technicalLogRepository.save(entity)).thenThrow(IllegalArgumentException.class);

        assertThrows(IllegalArgumentException.class, () -> technicalLogService.create(createLogRequest));
    }

    static Stream<Arguments> getTestDataForGetMethod() {
        return Stream.of(
                Arguments.of(
                        SearchMode.SOFT, List.of(), List.of(), "320f32fewoicne", Instant.now(), Instant.now()
                ),
                Arguments.of(
                        SearchMode.STRICT, List.of(), List.of(), "c290djifpnwo", Instant.now(), Instant.now()
                )
        );
    }

    @ParameterizedTest
    @MethodSource("getTestDataForGetMethod")
    void get_shouldReturnBusinessLogDtoList(SearchMode searchMode,
                                            List<LogLevel> levels,
                                            List<String> serviceNames,
                                            String correlationId,
                                            Instant fromDate,
                                            Instant toDate) {
        List<TechnicalLog> technicalLogs = List.of();
        List<TechnicalLogDto> expectedLogDtoList = List.of();

        when(technicalLogRepository.findAll(any(Specification.class))).thenReturn(technicalLogs);
        when(technicalLogMapper.toDtoList(technicalLogs)).thenReturn(expectedLogDtoList);

        List<TechnicalLogDto> resultedBusinessLogDtoList = technicalLogService.get(
                searchMode, levels, serviceNames, correlationId, fromDate, toDate
        );

        verify(technicalLogRepository).findAll(any(Specification.class));
        verify(technicalLogMapper).toDtoList(technicalLogs);

        verifyNoMoreInteractions(
                technicalLogRepository,
                technicalLogMapper
        );

        assertEquals(expectedLogDtoList, resultedBusinessLogDtoList);
    }

    static Stream<Arguments> getInvalidSearchParameters() {
        return Stream.of(
                Arguments.of(
                        List.of(), List.of(), "", null, null
                ),
                Arguments.of(
                        null, null, null, null, null
                )
        );
    }

    @ParameterizedTest
    @MethodSource("getInvalidSearchParameters")
    void get_whenInvalidSearchParametersSpecified_shouldThrowException(List<LogLevel> levels,
                                                                       List<String> serviceNames,
                                                                       String correlationId,
                                                                       Instant fromDate,
                                                                       Instant toDate) {

        assertThrows(SearchParametersInvalidException.class,
                () -> technicalLogService.get(SearchMode.STRICT, levels, serviceNames, correlationId, fromDate, toDate));
    }
}
