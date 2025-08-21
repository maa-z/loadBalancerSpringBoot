package com.example.loadBalancer.controller;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;




@SpringBootTest
@AutoConfigureMockMvc
class DispatchControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testPostOrders() throws Exception {
        String ordersJson = """
            [
                {"orderId": "ORD001", "latitude": 12.97, "longitude": 77.59, 
                 "address": "Bangalore", "packageWeight": 10, "priority": "HIGH"}
            ]
        """;

        mockMvc.perform(post("/api/dispatch/orders")
                        .contentType(String.valueOf(MediaType.APPLICATION_JSON))
                        .content(ordersJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("success"));
    }

    @Test
    void testPostVehicles() throws Exception {
        String vehiclesJson = """
            [
                {"vehicleId": "VEH001", "capacity": 100,
                 "currentLatitude": 12.97, "currentLongitude": 77.59,
                 "currentAddress": "Bangalore"}
            ]
        """;

        mockMvc.perform(post("/api/dispatch/vehicles")
                        .contentType(String.valueOf(MediaType.APPLICATION_JSON))
                        .content(vehiclesJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("success"));
    }

    @Test
    void testGetPlan() throws Exception {
        mockMvc.perform(get("/api/dispatch/plan"))
                .andExpect(status().isOk());
    }
}
