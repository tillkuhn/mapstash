package com.mapstash;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;
import org.springframework.boot.test.web.server.LocalServerPort;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, properties = "mapstash.auth.enabled=false")
public class SecurityIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private Environment env;

    @Test
    void whenAuthDisabled_allEndpointsAccessible() throws Exception {
        // Ensure property is false or not set
        String enabled = env.getProperty("mapstash.auth.enabled", "false");
        assertThat(enabled).isEqualTo("false").withFailMessage("Test requires mapstash.auth.enabled=false in test env");

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest homeReq = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:" + port + "/"))
                .GET()
                .build();
        HttpResponse<String> homeResp = client.send(homeReq, HttpResponse.BodyHandlers.ofString());
        assertThat(homeResp.statusCode()).isBetween(200, 299);

        HttpRequest apiReq = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:" + port + "/api/gpx/00000000-0000-0000-0000-000000000000"))
                .GET()
                .build();
        HttpResponse<String> apiResp = client.send(apiReq, HttpResponse.BodyHandlers.ofString());
        // We expect either 2xx or 404 depending on DB; not 302 redirect to login
        assertThat(apiResp.statusCode() / 100).isNotEqualTo(3);
    }
}
