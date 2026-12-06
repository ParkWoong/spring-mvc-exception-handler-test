package io.github.parkwoong.example;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import lombok.RequiredArgsConstructor;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.context.TestConstructor;

@SpringBootTest
@AutoConfigureMockMvc
@TestConstructor(autowireMode = TestConstructor.AutowireMode.ALL)
@RequiredArgsConstructor
class AdviceTest {
    private final MockMvc mvc;

    @Test
    void mapsExpectedAndUnexpectedErrors() throws Exception {
        mvc.perform(get("/sample/bad"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("API400"));
        mvc.perform(get("/sample/fail"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.message.errorMessage").value("Unexpected error"));
    }
}
