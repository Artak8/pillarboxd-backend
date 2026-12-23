
package com.artak.pillarboxd.rest;

import com.artak.pillarboxd.security.SecurityConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(
    controllers = EnvironmentController.class,
    properties = {
        "spring.application.name=Pillarboxd",
        "spring.application.version=0.0.3-SNAPSHOT",
        "cors.allowed-origins=http://localhost:5173"
    }
)
@Import(SecurityConfig.class)
class EnvironmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void pingShouldReturnAliveWithoutAuthentication() throws Exception {
        mockMvc.perform(get("/ping"))
            .andExpect(status().isOk())
            .andExpect(content().string("alive"));
    }

    @Test
    @WithMockUser
    void envShouldReturnApplicationInformation() throws Exception {
        mockMvc.perform(get("/env"))
            .andExpect(status().isOk())
            .andExpect(content().string(
                "App: Pillarboxd 0.0.3-SNAPSHOT, CORS: http://localhost:5173"
            ));
    }

    @Test
    @WithMockUser
    void rootShouldReturnApplicationInformation() throws Exception {
        mockMvc.perform(get("/"))
            .andExpect(status().isOk())
            .andExpect(content().string(
                "App: Pillarboxd 0.0.3-SNAPSHOT, CORS: http://localhost:5173"
            ));
    }

    @Test
    void envShouldRequireAuthentication() throws Exception {
        mockMvc.perform(get("/env"))
            .andExpect(status().isUnauthorized());
    }
}