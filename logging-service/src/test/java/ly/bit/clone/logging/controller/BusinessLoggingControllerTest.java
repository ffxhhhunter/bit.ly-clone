package ly.bit.clone.logging.controller;

import ly.bit.clone.logging.dto.business.BusinessLogDto;
import ly.bit.clone.logging.dto.business.CreateBusinessLogRequest;
import ly.bit.clone.logging.exception.SearchParametersInvalidException;
import ly.bit.clone.logging.service.BusinessLogService;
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
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BusinessLoggingController.class)
class BusinessLoggingControllerTest {
    private final String API_BASE_PATH = "/api/v1/logs/business-logs";

    @MockitoBean
    private BusinessLogService businessLogService;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void create_shouldReturnStatus201AndDto() throws Exception {
        CreateBusinessLogRequest createRequest = CreateBusinessLogRequest.builder()
                .serviceName("USER-SERVICE")
                .action("click")
                .userId(1L)
                .correlationId("3838-2938-2938-2929")
                .build();

        BusinessLogDto businessLogDto = BusinessLogDto.builder()
                .serviceName(createRequest.getServiceName())
                .action(createRequest.getAction())
                .userId(createRequest.getUserId())
                .correlationId(createRequest.getCorrelationId())
                .timestamp(Instant.now())
                .build();

        String createJson = objectMapper.writeValueAsString(createRequest);

        when(businessLogService.create(any(CreateBusinessLogRequest.class)))
                .thenReturn(businessLogDto);

        mockMvc.perform(post(API_BASE_PATH)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.service_name").value(businessLogDto.getServiceName()))
                .andExpect(jsonPath("$.action").value(businessLogDto.getAction()))
                .andExpect(jsonPath("$.user_id").value(businessLogDto.getUserId()))
                .andExpect(jsonPath("$.correlation_id").value(businessLogDto.getCorrelationId()));
    }

    static Stream<Arguments> getInvalidCreateRequestData() {
        return Stream.of(
                Arguments.of(
                        CreateBusinessLogRequest.builder()
                                .serviceName("")
                                .action("")
                                .userId(null)
                                .correlationId("")
                                .build()
                ),
                Arguments.of(
                        CreateBusinessLogRequest.builder()
                                .serviceName(null)
                                .action(null)
                                .userId(null)
                                .correlationId(null)
                                .build()
                ),
                Arguments.of(
                        CreateBusinessLogRequest.builder()
                                .serviceName("   ")
                                .action("   ")
                                .userId(null)
                                .correlationId("    ")
                                .build()
                )
        );
    }

    @ParameterizedTest
    @MethodSource("getInvalidCreateRequestData")
    void create_whenRequestDataInvalid_shouldReturnStatus400AndErrors(CreateBusinessLogRequest createRequest) throws Exception {
        String createJson = objectMapper.writeValueAsString(createRequest);

        mockMvc.perform(post(API_BASE_PATH)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.serviceName").value("Service name is required"))
                .andExpect(jsonPath("$.action").value("Action is required"))
                .andExpect(jsonPath("$.userId").value("User id is required"))
                .andExpect(jsonPath("$.correlationId").value("Correlation id is required"));
    }

    @Test
    void get_whenNoSearchParametersSpecified_shouldReturnStatus400() throws Exception {
        when(businessLogService.get(any(), any(), any(), any(), any(), any()))
                .thenThrow(SearchParametersInvalidException.class);

        mockMvc.perform(get(API_BASE_PATH)
                        .param("search-mode", "STRICT"))
                .andExpect(status().isBadRequest());
    }

    static List<BusinessLogDto> getDefaultDtoList() {
        return List.of(
                BusinessLogDto.builder()
                        .serviceName("USER-SERVICE")
                        .action("click")
                        .userId(1L)
                        .correlationId("2948-3929-4939-2939")
                        .timestamp(Instant.now())
                        .build(),
                BusinessLogDto.builder()
                        .serviceName("USER-SERVICE")
                        .action("write")
                        .userId(1L)
                        .correlationId("2948-3929-4939-2939")
                        .timestamp(Instant.now())
                        .build()
        );
    }

    static Stream<Arguments> getDataWithOneParameter() {
        return Stream.of(
                Arguments.of("service-names", "USER-SERVICE", getDefaultDtoList()),
                Arguments.of("user-ids", "1", getDefaultDtoList()),
                Arguments.of("correlation-id", "2948-3929-4939-2939", getDefaultDtoList()),
                Arguments.of("from-date", "2025-12-13T10:15:30Z", getDefaultDtoList()),
                Arguments.of("to-date", "2025-12-13T10:15:30Z", getDefaultDtoList())
        );
    }

    @ParameterizedTest
    @MethodSource("getDataWithOneParameter")
    void get_whenOneParameterSpecified_shouldReturnStatus200AndDto(String parameterName,
                                                                   String parameterValue,
                                                                   List<BusinessLogDto> expectedDtoList) throws Exception {
        when(businessLogService.get(any(), any(), any(), any(), any(), any()))
                .thenReturn(expectedDtoList);

        mockMvc.perform(get(API_BASE_PATH)
                        .param("search-mode", "SOFT")
                        .param(parameterName, parameterValue))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$", hasSize(expectedDtoList.size())));
    }

    @Test
    void get_whenAllParameterSpecified_shouldReturnStatus200AndDto() throws Exception {
        List<BusinessLogDto> expectedDtoList = getDefaultDtoList();

        when(businessLogService.get(any(), any(), any(), any(), any(), any()))
                .thenReturn(expectedDtoList);

        mockMvc.perform(get(API_BASE_PATH)
                        .param("search-mode", "SOFT")
                        .param("service-names", "USER-SERVICE")
                        .param("user-ids", "1")
                        .param("correlation-id", "2948-3929-4939-2939")
                        .param("from-date", "2024-12-13T10:15:30Z")
                        .param("to-date", "2024-12-13T10:15:30Z"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$", hasSize(expectedDtoList.size())));
    }
}
