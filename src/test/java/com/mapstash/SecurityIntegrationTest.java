package com.mapstash;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.core.env.Environment;
import org.springframework.web.context.WebApplicationContext;
import org.junit.jupiter.api.BeforeEach;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@SpringBootTest(properties = "mapstash.auth.enabled=false")
public class SecurityIntegrationTest {

    private MockMvc mockMvc;

    @Autowired
    private WebApplicationContext webAppContext;

    @Autowired
    private Environment env;

    @BeforeEach
    void setup() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(this.webAppContext).build();
    }

    @Test
    void whenAuthDisabled_allEndpointsAccessible() throws Exception {
        // Ensure property is false or not set
        String enabled = env.getProperty("mapstash.auth.enabled", "false");
        assertThat(enabled).isEqualTo("false").withFailMessage("Test requires mapstash.auth.enabled=false in test env");

        MvcResult home = mockMvc.perform(get("/"))
                .andReturn();
        int homeStatus = home.getResponse().getStatus();
        assertThat(homeStatus).isBetween(200, 299);

        MvcResult api = mockMvc.perform(get("/api/gpx/00000000-0000-0000-0000-000000000000"))
                .andReturn();
        int apiStatus = api.getResponse().getStatus();
        // We expect either 2xx or 404 depending on DB; not 302 redirect to login
        assertThat(apiStatus / 100).isNotEqualTo(3);
    }
}
