package org.example.ASD_C7_M3L207_Activity.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest
@AutoConfigureMockMvc
class CalculatorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private WebApplicationContext webApplicationContext;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    @Test
    void testAddition() throws Exception {
        mockMvc.perform(get("/calculator/calculate")
                        .param("num1", "5")
                        .param("num2", "3")
                        .param("operation", "add"))
                .andExpect(status().isOk())
                .andExpect(content().string("8.0"));
    }

    @Test
    void testSubtraction() throws Exception {
        mockMvc.perform(get("/calculator/calculate")
                        .param("num1", "10")
                        .param("num2", "4")
                        .param("operation", "subtract"))
                .andExpect(status().isOk())
                .andExpect(content().string("6.0"));
    }

    @Test
    void testMultiplication() throws Exception {
        mockMvc.perform(get("/calculator/calculate")
                        .param("num1", "3")
                        .param("num2", "7")
                        .param("operation", "multiply"))
                .andExpect(status().isOk())
                .andExpect(content().string("21.0"));
    }

    @Test
    void testDivision() throws Exception {
        mockMvc.perform(get("/calculator/calculate")
                        .param("num1", "20")
                        .param("num2", "4")
                        .param("operation", "divide"))
                .andExpect(status().isOk())
                .andExpect(content().string("5.0"));
    }

    @Test
    void testDivisionByZero() throws Exception {
        mockMvc.perform(get("/calculator/calculate")
                        .param("num1", "20")
                        .param("num2", "0")
                        .param("operation", "divide"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testInvalidOperation() throws Exception {
        mockMvc.perform(get("/calculator/calculate")
                        .param("num1", "5")
                        .param("num2", "3")
                        .param("operation", "invalid"))
                .andExpect(status().isBadRequest());
    }
}