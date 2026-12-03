package com.arete.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.client.RestTestClient;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("dev")
class DevelopmentOpenApiTest {

    @LocalServerPort
    private int port;

    private RestTestClient api;

    @BeforeEach
    void connect() {
        api = RestTestClient.bindToServer().baseUrl("http://localhost:" + port).build();
    }

    @Test
    void publishesTheVersionedJsonContract() {
        api.get().uri("/v3/api-docs").accept(MediaType.APPLICATION_JSON).exchange()
                .expectStatus().isOk()
                .expectHeader().contentTypeCompatibleWith(MediaType.APPLICATION_JSON)
                .expectBody()
                .jsonPath("$.openapi").isNotEmpty()
                .jsonPath("$.paths['/api/v1/status'].get.responses['200'].content['application/json'].schema['$ref']")
                .isEqualTo("#/components/schemas/StatusResponse")
                .jsonPath("$.components.schemas.StatusResponse.properties.status.type").isEqualTo("string");
    }

    @Test
    void servesInteractiveDocumentation() {
        api.get().uri("/swagger-ui.html").exchange()
                .expectStatus().is3xxRedirection()
                .expectHeader().valueEquals(HttpHeaders.LOCATION, "/swagger-ui/index.html");

        api.get().uri("/swagger-ui/index.html").accept(MediaType.TEXT_HTML).exchange()
                .expectStatus().isOk()
                .expectHeader().contentTypeCompatibleWith(MediaType.TEXT_HTML)
                .expectBody(String.class).value(body -> assertThat(body).contains("<title>Swagger UI</title>"));
    }
}
