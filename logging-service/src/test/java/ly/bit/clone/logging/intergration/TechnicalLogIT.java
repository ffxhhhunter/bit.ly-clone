package ly.bit.clone.logging.intergration;

import ly.bit.clone.logging.dto.LogLevel;
import ly.bit.clone.logging.dto.SearchMode;
import ly.bit.clone.logging.dto.technical.CreateTechnicalLogRequest;
import ly.bit.clone.logging.service.TechnicalLogService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;
import java.util.stream.Stream;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TechnicalLogIT {
    private final String API_BASE_PATH = "/api/v1/logs/technical-logs";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private TechnicalLogService technicalLogService;

    @Test
    @Sql(scripts = {"/data/technical-log/clean.sql", "/data/technical-log/insert.sql"})
    void create_shouldReturnStatus201AndSavedDto() throws Exception {
        CreateTechnicalLogRequest createRequest = CreateTechnicalLogRequest.builder()
                .level(LogLevel.DEBUG)
                .serviceName("USER-SERVICE")
                .cause("User not found")
                .message("user with id 1 not found.")
                .stacktrace("some stacktrace")
                .correlationId("3838-2938-2938-2929")
                .build();

        String createJson = objectMapper.writeValueAsString(createRequest);

        mockMvc.perform(post(API_BASE_PATH)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.level").value(createRequest.getLevel().name()))
                .andExpect(jsonPath("$.service_name").value(createRequest.getServiceName()))
                .andExpect(jsonPath("$.cause").value(createRequest.getCause()))
                .andExpect(jsonPath("$.message").value(createRequest.getMessage()))
                .andExpect(jsonPath("$.stacktrace").value(createRequest.getStacktrace()))
                .andExpect(jsonPath("$.correlation_id").value(createRequest.getCorrelationId()));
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
    @Sql(scripts = {"/data/technical-log/clean.sql", "/data/technical-log/insert.sql"})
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
    @Sql(scripts = {"/data/technical-log/clean.sql", "/data/technical-log/insert.sql"})
    void get_whenAllParametersNotSpecified_shouldReturnStatus400() throws Exception {
        mockMvc.perform(get(API_BASE_PATH)
                .param("search-mode", "SOFT"))
                .andExpect(status().isBadRequest());
    }

    static Stream<Arguments> getWhenOneParameterSpecified() {
        return Stream.of(
                Arguments.of("levels", "INFO", 2),
                Arguments.of("service-names", "USER-SERVICE", 5),
                Arguments.of("correlation-id", "0000-0000-0000-9382", 5),
                Arguments.of("from-date", "2025-12-13T10:15:30Z", 2),
                Arguments.of("to-date", "2025-12-13T10:15:30Z", 8)
        );
    }

    @ParameterizedTest
    @MethodSource("getWhenOneParameterSpecified")
    @Sql(scripts = {"/data/technical-log/clean.sql", "/data/technical-log/insert.sql"})
    void get_whenOneSearchParameterSpecified(String parameterName,
                                             String parameterValue,
                                             int expectedResponseArraySize) throws Exception {
        mockMvc.perform(get(API_BASE_PATH)
                .param("search-mode", "STRICT")
                .param(parameterName, parameterValue))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$", hasSize(expectedResponseArraySize)));
    }

    static Stream<Arguments> getWhenAllSearchParametersSpecified() {
        return Stream.of(
                Arguments.of(
                        SearchMode.STRICT, LogLevel.INFO, "USER-SERVICE", "0000-0000-0000-9382",
                        Instant.parse("2025-12-13T12:00:00Z"),
                        Instant.parse("2025-12-13T13:00:00Z"),
                        1
                ),
                Arguments.of(
                        SearchMode.SOFT, LogLevel.INFO, "USER-SERVICE", "0000-0000-0000-9382",
                        Instant.parse("2025-12-13T12:00:00Z"),
                        Instant.parse("2025-12-13T13:00:00Z"),
                        10
                )
        );
    }

    @ParameterizedTest
    @MethodSource("getWhenAllSearchParametersSpecified")
    @Sql(scripts = {"/data/technical-log/clean.sql", "/data/technical-log/insert.sql"})
    void get_whenAllSearchParametersSpecified_shouldReturnStatus200AndDtoList(SearchMode searchMode,
                                                                              LogLevel level,
                                                                              String serviceNames,
                                                                              String correlationId,
                                                                              Instant fromDate,
                                                                              Instant toDate,
                                                                              int expectedResponseArraySize) throws Exception {
        mockMvc.perform(get(API_BASE_PATH)
                        .param("search-mode", searchMode.name())
                        .param("level", level.name())
                        .param("service-names", serviceNames)
                        .param("correlation-id", correlationId)
                        .param("from-date", fromDate.toString())
                        .param("to-date", toDate.toString()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$", hasSize(expectedResponseArraySize)));
    }
}
