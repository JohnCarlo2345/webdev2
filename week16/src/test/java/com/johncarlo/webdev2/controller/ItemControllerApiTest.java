package com.johncarlo.webdev2.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithAnonymousUser;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class ItemControllerApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @WithAnonymousUser
    public void anonymousGetItemsIsDenied() throws Exception {
        mockMvc.perform(get("/api/items"))
                .andExpect(status().is4xxClientError());
    }

    @Test
    @WithMockUser(roles = "READER")
    public void readerCanReadItems() throws Exception {
        mockMvc.perform(get("/api/items"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "READER")
    public void readerCannotCreateItem() throws Exception {
        mockMvc.perform(post("/api/items")
                        .contentType("application/json")
                        .content("{\"name\":\"Test\"}"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "MANAGER")
    public void managerCanCreateItem() throws Exception {
        mockMvc.perform(post("/api/items")
                        .contentType("application/json")
                        .content("{\"name\":\"ManagerItem\"}"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "MANAGER")
    public void getItemNotFoundReturns404() throws Exception {
        mockMvc.perform(get("/api/items/99999"))
                .andExpect(status().is4xxClientError());
    }
}

