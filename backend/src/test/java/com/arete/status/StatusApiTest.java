package com.arete.status;

import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.json.JsonCompareMode;
import org.springframework.test.web.servlet.client.RestTestClient;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class StatusApiTest {

    @LocalServerPort
    private int port;

    private RestTestClient api;

    @BeforeEach
    void connect() {
        api = RestTestClient.bindToServer().baseUrl("http://localhost:" + port).build();
    }

    @Test
    void returnsVersionedStatusAsJson() {
        api.get().uri("/api/v1/status").accept(MediaType.APPLICATION_JSON).exchange()
                .expectStatus().isOk()
                .expectHeader().contentTypeCompatibleWith(MediaType.APPLICATION_JSON)
                .expectBody().json("{\"status\":\"UP\"}", JsonCompareMode.STRICT);
    }

    @Test
    void returnsProblemDetailsForAnUnknownApiRoute() {
        assertProblem(HttpMethod.GET, "/api/v1/missing", HttpStatus.NOT_FOUND);
    }

    @Test
    void returnsProblemDetailsForAnUnsupportedMethod() {
        assertProblem(HttpMethod.POST, "/api/v1/status", HttpStatus.METHOD_NOT_ALLOWED);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "/v3/api-docs",
            "/v3/api-docs.yaml",
            "/v3/api-docs/swagger-config",
            "/swagger-ui.html",
            "/swagger-ui/index.html",
            "/webjars/swagger-ui/index.html"
    })
    void doesNotServeOpenApiOutsideDevelopment(String path) {
        api.get().uri(path).exchange().expectStatus().isNotFound();
    }

    private void assertProblem(HttpMethod method, String path, HttpStatus status) {
        api.method(method).uri(path).accept(MediaType.APPLICATION_PROBLEM_JSON).exchange()
                .expectStatus().isEqualTo(status)
                .expectHeader().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON)
                .expectBody(new ParameterizedTypeReference<Map<String, Object>>() {})
                .value(body -> {
                    // RFC 9457 treats an omitted type as about:blank.
                    assertThat(body.getOrDefault("type", "about:blank")).isEqualTo("about:blank");
                    assertThat(body).containsEntry("title", status.getReasonPhrase())
                            .containsEntry("status", status.value())
                            .containsEntry("instance", path);
                    assertThat(body.get("detail")).isInstanceOfSatisfying(String.class,
                            detail -> assertThat(detail).isNotBlank());
                });
    }
}
