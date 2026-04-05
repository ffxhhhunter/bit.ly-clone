package ly.bit.clone.link.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import ly.bit.clone.link.web.dto.CreateLinkRequest;
import ly.bit.clone.link.web.dto.LinkResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.TimeZone;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static util.TestResources.buildCreateLinkRequest;

@Testcontainers
public abstract class IntegrationTestBase {
    @Autowired
    protected MockMvc mockMvc;

    @Autowired
    protected ObjectMapper objectMapper;

    static {
        TimeZone.setDefault(TimeZone.getTimeZone("Europe/Kyiv"));
    }

    @Container
    protected static final PostgreSQLContainer<?> container = new PostgreSQLContainer<>("postgres:14")
            .withDatabaseName("link_service")
            .withUsername("root")
            .withPassword("root");

    @DynamicPropertySource
    protected static void setContainer(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", container::getJdbcUrl);
        registry.add("spring.datasource.username", container::getUsername);
        registry.add("spring.datasource.password", container::getPassword);
    }

    protected LinkResponse createLink() throws Exception {
        CreateLinkRequest createLinkRequest = buildCreateLinkRequest();
        String createRequestJson = objectMapper.writeValueAsString(createLinkRequest);

        String responseJson = mockMvc.perform(post("/api/v1/links")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createRequestJson))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        return objectMapper.readValue(responseJson, LinkResponse.class);
    }
}
