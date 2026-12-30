package com.artak.pillarboxd.rest;

import com.artak.pillarboxd.config.SecurityConfig;
import com.artak.pillarboxd.controller.TextController;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(
    controllers = TextController.class,
    properties = {
        "cors.allowed-origins=http://localhost:5173"
    }
)
@Import(SecurityConfig.class)
class TextControllerUnitTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @WithMockUser
    void shouldReturnHelloWorld() throws Exception {
        mockMvc.perform(get("/api/rest/text"))
            .andExpect(status().isOk())
            .andExpect(content().string("Hello World!"));
    }

    @Test
    void shouldRequireAuthentication() throws Exception {
        mockMvc.perform(get("/api/rest/text"))
            .andExpect(status().isUnauthorized());
    }
}