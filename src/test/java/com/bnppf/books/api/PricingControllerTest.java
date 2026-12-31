package com.bnppf.books.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class PricingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnCalculatedPriceForValidBasket() throws Exception {
        mockMvc.perform(post("/api/v1/pricing")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "items": [
                                    {"title": "Clean Code", "quantity": 2},
                                    {"title": "Clean Architecture", "quantity": 1}
                                  ]
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalPrice").value(145.00))
                .andExpect(jsonPath("$.currency").value("EUR"));
    }

    @Test
    void shouldAcceptBookTitlesWithDifferentCasing() throws Exception {
        mockMvc.perform(post("/api/v1/pricing")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "items": [
                                    {"title": "clean code", "quantity": 1}
                                  ]
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalPrice").value(50.00));
    }

    @Test
    void shouldRejectUnknownBookTitles() throws Exception {
        mockMvc.perform(post("/api/v1/pricing")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "items": [
                                    {"title": "Unknown Book", "quantity": 1}
                                  ]
                                }
                                """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldRejectFractionalBookQuantities() throws Exception {
        mockMvc.perform(post("/api/v1/pricing")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "items": [
                                    {"title": "Clean Code", "quantity": 1.5}
                                  ]
                                }
                                """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldRejectUnsupportedContentType() throws Exception {
        mockMvc.perform(post("/api/v1/pricing")
                        .contentType(MediaType.TEXT_PLAIN)
                        .content("some text"))
                .andExpect(status().isUnsupportedMediaType());
    }
}