package ly.bit.clone.logging.controller;

import ly.bit.clone.logging.dto.LogLevel;
import ly.bit.clone.logging.dto.technical.CreateTechnicalLogRequest;
import ly.bit.clone.logging.dto.technical.TechnicalLogDto;
import ly.bit.clone.logging.exception.SearchParametersInvalidException;
import ly.bit.clone.logging.service.TechnicalLogService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;
import java.util.List;
import java.util.stream.Stream;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TechnicalLoggingController.class)
class TechnicalLoggingControllerTest {
    private final String API_BASE_PATH = "/api/v1/logs/technical-logs";

    @MockitoBean
    private TechnicalLogService technicalLogService;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void create_shouldReturnStatus201AndDto() throws Exception {
        CreateTechnicalLogRequest createRequest = CreateTechnicalLogRequest.builder()
                .level(LogLevel.DEBUG)
                .serviceName("USER-SERVICE")
                .cause("User not found")
                .message("user with id 1 not found.")
                .stacktrace("some stacktrace")
                .correlationId("3838-2938-2938-2929")
                .build();

        TechnicalLogDto technicalLogDto = TechnicalLogDto.builder()
                .level(createRequest.getLevel())
                .serviceName(createRequest.getServiceName())
                .cause(createRequest.getCause())
                .message(createRequest.getMessage())
                .stacktrace(createRequest.getStacktrace())
                .correlationId(createRequest.getCorrelationId())
                .timestamp(Instant.now())
                .build();

        String createJson = objectMapper.writeValueAsString(createRequest);

        when(technicalLogService.create(any(CreateTechnicalLogRequest.class)))
                .thenReturn(technicalLogDto);

        mockMvc.perform(post(API_BASE_PATH)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.level").value(technicalLogDto.getLevel().name()))
                .andExpect(jsonPath("$.service_name").value(technicalLogDto.getServiceName()))
                .andExpect(jsonPath("$.cause").value(technicalLogDto.getCause()))
                .andExpect(jsonPath("$.message").value(technicalLogDto.getMessage()))
                .andExpect(jsonPath("$.stacktrace").value(technicalLogDto.getStacktrace()))
                .andExpect(jsonPath("$.correlation_id").value(technicalLogDto.getCorrelationId()));
    }

    static Stream<Arguments> getInvalidCreateRequestData() {
        return Stream.of(
                Arguments.of(
                        CreateTechnicalLogRequest.builder()
                                .level(null)
                                .serviceName("")
                                .cause("")
                                .message("")
                                .stacktrace("")
                                .correlationId("")
                                .build()
                ),
                Arguments.of(
                        CreateTechnicalLogRequest.builder()
                                .level(null)
                                .serviceName(null)
                                .cause(null)
                                .message(null)
                                .stacktrace(null)
                                .correlationId(null)
                                .build()
                ),
                Arguments.of(
                        CreateTechnicalLogRequest.builder()
                                .level(null)
                                .serviceName("   ")
                                .cause("   ")
                                .message("   ")
                                .stacktrace("    ")
                                .correlationId("    ")
                                .build()
                )
        );
    }

    @ParameterizedTest
    @MethodSource("getInvalidCreateRequestData")
    void create_whenRequestDataInvalid_shouldReturnStatus400AndErrors(CreateTechnicalLogRequest createRequest) throws Exception {
        String createJson = objectMapper.writeValueAsString(createRequest);

        mockMvc.perform(post(API_BASE_PATH)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.level").value("Level is required"))
                .andExpect(jsonPath("$.serviceName").value("Service name is required"))
                .andExpect(jsonPath("$.cause").value("Cause is required"))
                .andExpect(jsonPath("$.message").value("Message is required"))
                .andExpect(jsonPath("$.stacktrace").value("Stacktrace is required"))
                .andExpect(jsonPath("$.correlationId").value("Correlation id is required"));
    }

    @Test
    void get_whenNoSearchParametersSpecified_shouldReturnStatus400() throws Exception {
        when(technicalLogService.get(any(), any(), any(), any(), any(), any()))
                .thenThrow(SearchParametersInvalidException.class);

        mockMvc.perform(get(API_BASE_PATH)
                        .param("search-mode", "STRICT"))
                .andExpect(status().isBadRequest());
    }

    static List<TechnicalLogDto> getDefaultDtoList() {
        return List.of(
                TechnicalLogDto.builder()
                        .level(LogLevel.INFO)
                        .serviceName("USER-SERVICE")
                        .cause("Stack overflow error")
                        .message("Insufficient amount of memory left")
                        .stacktrace("")
                        .correlationId("2948-3929-4939-2939")
                        .timestamp(Instant.now())
                        .build(),
                TechnicalLogDto.builder()
                        .level(LogLevel.INFO)
                        .serviceName("USER-SERVICE")
                        .cause("Cannot parse metadata")
                        .message("Object mapper threw an exception ResolveJsonException")
                        .stacktrace("")
                        .correlationId("2948-3929-4939-2939")
                        .timestamp(Instant.now())
                        .build()
        );
    }

    static Stream<Arguments> getDataWithOneParameter() {
        return Stream.of(
                Arguments.of("levels", "INFO", getDefaultDtoList()),
                Arguments.of("service-names", "USER-SERVICE", getDefaultDtoList()),
                Arguments.of("correlation-id", "2948-3929-4939-2939", getDefaultDtoList()),
                Arguments.of("from-date", "2025-12-13T10:15:30Z", getDefaultDtoList()),
                Arguments.of("to-date", "2025-12-13T10:15:30Z", getDefaultDtoList())
        );
    }

    @ParameterizedTest
    @MethodSource("getDataWithOneParameter")
    void get_whenOneParameterSpecified_shouldReturnStatus200AndDto(String parameter,
                                                                   String value,
                                                                   List<TechnicalLogDto> expectedDtoList) throws Exception {
        when(technicalLogService.get(any(), any(), any(), any(), any(), any()))
                .thenReturn(expectedDtoList);

        mockMvc.perform(get(API_BASE_PATH)
                        .param("search-mode", "SOFT")
                        .param(parameter, value))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$", hasSize(expectedDtoList.size())));
    }

    @Test
    void get_whenAllParameterSpecified_shouldReturnStatus200AndDto() throws Exception {
        List<TechnicalLogDto> expectedDtoList = getDefaultDtoList();

        when(technicalLogService.get(any(), any(), any(), any(), any(), any()))
                .thenReturn(expectedDtoList);

        mockMvc.perform(get(API_BASE_PATH)
                        .param("search-mode", "SOFT")
                        .param("levels", "DEBUG")
                        .param("service-names", "USER-SERVICE")
                        .param("correlation-id", "2948-3929-4939-2939")
                        .param("from-date", "2024-12-13T10:15:30Z")
                        .param("to-date", "2024-12-13T10:15:30Z"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$", hasSize(expectedDtoList.size())));
    }
}
