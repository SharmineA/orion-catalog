package com.sharmine.orioncatalog;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CatalogControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void listsPublishedProducts() throws Exception {
        mvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.total", greaterThan(0)))
                .andExpect(jsonPath("$.items", hasSize(greaterThan(0))));
    }

    @Test
    void filtersByCategoryAndQuery() throws Exception {
        mvc.perform(get("/api/products").param("category", "coffee").param("q", "Sagada"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items[0].sku").value("ORB-001"));
    }

    @Test
    void findsSku() throws Exception {
        mvc.perform(get("/api/products/PAN-210"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Muscovado 500g"));
    }

    @Test
    void unknownSkuIs404() throws Exception {
        mvc.perform(get("/api/products/NOPE"))
                .andExpect(status().isNotFound());
    }
}
