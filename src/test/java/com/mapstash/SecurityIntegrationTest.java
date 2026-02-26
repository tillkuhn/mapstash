package com.mapstash;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class SecurityIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private Environment env;

    @Test
    void whenAuthDisabled_allEndpointsAccessible() {
        // Ensure property is false or not set
        String enabled = env.getProperty("mapstash.auth.enabled", "false");
        assertThat(enabled).isEqualTo("false").withFailMessage("Test requires mapstash.auth.enabled=false in test env");

        ResponseEntity<String> home = restTemplate.getForEntity("/", String.class);
        assertThat(home.getStatusCode().is2xxSuccessful()).isTrue();

        ResponseEntity<String> api = restTemplate.getForEntity("/api/gpx/00000000-0000-0000-0000-000000000000", String.class);
        // We expect either 2xx or 404 depending on DB; not 302 redirect to login
        assertThat(api.getStatusCode().is3xxRedirection()).isFalse();
    }
}
