package com.catalog;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class AuthCsrfTest {
    @Autowired MockMvc mvc;

    @Test void anonymousClientCanObtainAnUncacheableCsrfToken() throws Exception {
        mvc.perform(get("/api/v1/catalog/auth/csrf"))
            .andExpect(status().isOk())
            .andExpect(header().string("Cache-Control", "no-store"))
            .andExpect(jsonPath("$.status").value("SUCCESS"))
            .andExpect(jsonPath("$.data.headerName").value("X-CSRF-TOKEN"))
            .andExpect(jsonPath("$.data.token").isNotEmpty());
    }
}
