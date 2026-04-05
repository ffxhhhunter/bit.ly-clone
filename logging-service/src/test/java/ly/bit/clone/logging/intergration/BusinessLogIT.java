package ly.bit.clone.logging.intergration;

import ly.bit.clone.logging.dto.SearchMode;
import ly.bit.clone.logging.dto.business.CreateBusinessLogRequest;
import ly.bit.clone.logging.service.BusinessLogService;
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
class BusinessLogIT {
    private final String API_BASE_PATH = "/api/v1/logs/business-logs";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private BusinessLogService businessLogService;

    @Test
    @Sql(scripts = {"/data/business-log/clean.sql", "/data/business-log/insert.sql"})
    void create_shouldReturnStatus201AndSavedDto() throws Exception {
        CreateBusinessLogRequest createRequest = CreateBusinessLogRequest.builder()
                .serviceName("INVENTORY-SERVICE")
                .action("send message")
                .userId(23L)
                .correlationId("2384-2934-2938-2934")
                .build();
        String createJson = objectMapper.writeValueAsString(createRequest);

        mockMvc.perform(post(API_BASE_PATH)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.service_name").value(createRequest.getServiceName()))
                .andExpect(jsonPath("$.action").value(createRequest.getAction()))
                .andExpect(jsonPath("$.user_id").value(createRequest.getUserId()))
                .andExpect(jsonPath("$.correlation_id").value(createRequest.getCorrelationId()));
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
    @Sql(scripts = {"/data/business-log/clean.sql", "/data/business-log/insert.sql"})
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
    @Sql(scripts = {"/data/business-log/clean.sql", "/data/business-log/insert.sql"})
    void get_whenAllParametersNotSpecified_shouldReturnStatus400() throws Exception {
        mockMvc.perform(get(API_BASE_PATH)
                .param("search-mode", "SOFT"))
                .andExpect(status().isBadRequest());
    }

    static Stream<Arguments> getWhenOneParameterSpecified() {
        return Stream.of(
                Arguments.of("service-names", "USER-SERVICE", 4),
                Arguments.of("user-ids", "1", 0),
                Arguments.of("correlation-id", "0000-0000-0000-2939", 2),
                Arguments.of("from-date", "2025-12-15T17:00:00Z", 3),
                Arguments.of("to-date", "2025-12-05T03:00:00Z", 2)
        );
    }

    @ParameterizedTest
    @MethodSource("getWhenOneParameterSpecified")
    @Sql(scripts = {"/data/business-log/clean.sql", "/data/business-log/insert.sql"})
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
                        SearchMode.STRICT, "USER-SERVICE", "3", "click", "2034-3929-2944-2939", "2025-12-15T16:00:00Z", "2025-12-15T18:00:00Z",
                        2
                ),
                Arguments.of(
                        SearchMode.SOFT, "USER-SERVICE", "3", "click", "2034-3929-2944-2939", "2025-12-15T16:00:00Z", "2025-12-15T18:00:00Z",
                        10
                )
        );
    }

    @ParameterizedTest
    @MethodSource("getWhenAllSearchParametersSpecified")
    @Sql(scripts = {"/data/business-log/clean.sql", "/data/business-log/insert.sql"})
    void get_whenAllSearchParametersSpecified_shouldReturnStatus200AndDtoList(SearchMode searchMode,
                                                                              String serviceNames,
                                                                              String userIds,
                                                                              String action,
                                                                              String correlationId,
                                                                              Instant fromDate,
                                                                              Instant toDate,
                                                                              int expectedResponseArraySize) throws Exception {
        mockMvc.perform(get(API_BASE_PATH)
                        .param("search-mode", searchMode.name())
                        .param("service-names", serviceNames)
                        .param("user-ids", userIds)
                        .param("action", action)
                        .param("correlation-id", correlationId)
                        .param("from-date", fromDate.toString())
                        .param("to-date", toDate.toString()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$", hasSize(expectedResponseArraySize)));
    }
}
