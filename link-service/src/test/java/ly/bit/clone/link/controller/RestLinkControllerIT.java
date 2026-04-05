package ly.bit.clone.link.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import ly.bit.clone.link.config.LinkServiceProperties;
import ly.bit.clone.link.repository.LinkRepository;
import ly.bit.clone.link.web.dto.CreateLinkRequest;
import ly.bit.clone.link.web.dto.LinkResponse;
import ly.bit.clone.link.web.dto.UpdateLinkRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;

import java.util.List;
import java.util.stream.Stream;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static util.TestResources.*;

@SpringBootTest
@AutoConfigureMockMvc
public class RestLinkControllerIT extends IntegrationTestBase {
    @Autowired
    private LinkServiceProperties linkServiceProperties;

    @Autowired
    private LinkRepository linkRepository;

    @BeforeEach
    void setUp() {
        linkRepository.deleteAll();
    }

    @Test
    void create_shouldReturn201StatusWithResponse() throws Exception {
        CreateLinkRequest createLinkRequest = buildCreateLinkRequest();
        String createRequestJson = objectMapper.writeValueAsString(createLinkRequest);

        mockMvc.perform(post("/api/v1/links")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createRequestJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.owner_id").value(createLinkRequest.ownerId().toString()))
                .andExpect(jsonPath("$.original_link").value(createLinkRequest.originalLink()))
                .andExpect(jsonPath("$.shorted_link").exists())
                .andExpect(jsonPath("$.created_at").exists());
    }

    @ParameterizedTest
    @MethodSource("provideAllCreateRequestArguments")
    void create_shouldReturn400Status_onRequestValidationError(CreateLinkRequest createLinkRequest) throws Exception {
        String createRequestJson = objectMapper.writeValueAsString(createLinkRequest);

        mockMvc.perform(post("/api/v1/links")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createRequestJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getAllByOwnerId_shouldReturn200StatusWithResponseList() throws Exception {
        List<LinkResponse> expectedResponseList = List.of(createLink());

        mockMvc.perform(get("/api/v1/links/%s".formatted(OWNER_ID))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$", hasSize(expectedResponseList.size())));
    }

    @Test
    void getALlByOwnerId_shouldReturn200StatusWithEmptyList_onMissingLinks() throws Exception {
        mockMvc.perform(get("/api/v1/links/%s".formatted(OWNER_ID))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    @Test
    void updateById_shouldReturn200StatusWithUpdatedResponse() throws Exception {
        LinkResponse linkResponse = createLink();

        UpdateLinkRequest updateLinkRequest = buildUpdateLinkRequest();
        String updateRequestJson = objectMapper.writeValueAsString(updateLinkRequest);

        mockMvc.perform(patch("/api/v1/links/%s".formatted(linkResponse.id()))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updateRequestJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(linkResponse.id().toString()))
                .andExpect(jsonPath("$.owner_id").value(linkResponse.ownerId().toString()))
                .andExpect(jsonPath("$.original_link").value(updateLinkRequest.originalLink()))
                .andExpect(jsonPath("$.shorted_link").value(linkResponse.shortedLink()));
    }

    @Test
    void updateById_shouldReturn400Status_onMissingLink() throws Exception {
        UpdateLinkRequest updateLinkRequest = buildUpdateLinkRequest();
        String updateRequestJson = objectMapper.writeValueAsString(updateLinkRequest);

        mockMvc.perform(patch("/api/v1/links/%s".formatted(LINK_ID))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updateRequestJson))
                .andExpect(status().isNotFound());
    }

    @ParameterizedTest
    @MethodSource("provideAllUpdateRequestArguments")
    void updateById_shouldReturn400Status_onRequestValidationError(UpdateLinkRequest updateLinkRequest) throws Exception {
        String updateRequestJson = objectMapper.writeValueAsString(updateLinkRequest);

        mockMvc.perform(patch("/api/v1/links/%s".formatted(LINK_ID))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updateRequestJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    void deleteById_shouldDelete() throws Exception {
        LinkResponse linkResponse = createLink();

        mockMvc.perform(delete("/api/v1/links/%s".formatted(linkResponse.id()))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    static Stream<Arguments> provideAllCreateRequestArguments() {
        return Stream.of(
                Arguments.of(new CreateLinkRequest(null, null)),
                Arguments.of(new CreateLinkRequest(null, "")),
                Arguments.of(new CreateLinkRequest(null, "    "))
        );
    }

    static Stream<Arguments> provideAllUpdateRequestArguments() {
        return Stream.of(
                Arguments.of(new UpdateLinkRequest(null)),
                Arguments.of(new UpdateLinkRequest("")),
                Arguments.of(new UpdateLinkRequest("    "))
        );
    }
}
