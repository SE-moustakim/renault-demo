package com.example.renaultdemo.controller;

import com.example.renaultdemo.model.Garage;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class GarageControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreateAndGetGarage() throws Exception {
        Garage garage = new Garage();
        garage.setName("Test Garage");
        garage.setAddress("1 rue test");
        garage.setTelephone("0102030405");
        garage.setEmail("test@garage.com");
        String json = objectMapper.writeValueAsString(garage);
        String response = mockMvc.perform(post("/api/garages")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        Garage created = objectMapper.readValue(response, Garage.class);
        mockMvc.perform(get("/api/garages/" + created.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Test Garage"));
    }
}
