package org.example.categorysample;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.regex.Pattern;

import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CategorySampleApplicationTests {
    private static final Pattern UUID_FIELD = Pattern.compile("\"uuid\"\\s*:\\s*\"([^\"]+)\"");

    private final MockMvc mockMvc;

    CategorySampleApplicationTests(@Autowired MockMvc mockMvc) {
        this.mockMvc = mockMvc;
    }

    @Test
    void contextLoads() {
    }

    @Test
    void categoryLifecycle() throws Exception {
        MvcResult createResult = mockMvc.perform(post("/api/v1/categories")
                        .contentType(APPLICATION_JSON)
                        .content("""
                                {
                                  "categoryName": "Coffee",
                                  "categoryDescription": "Hot and iced coffee"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.uuid").isNotEmpty())
                .andReturn();
        var uuidMatcher = UUID_FIELD.matcher(createResult.getResponse().getContentAsString());
        if (!uuidMatcher.find()) {
            throw new AssertionError("Created category response did not contain a uuid");
        }
        String uuid = uuidMatcher.group(1);

        mockMvc.perform(get("/api/v1/categories/{uuid}", uuid))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.categoryName").value("Coffee"));

        mockMvc.perform(patch("/api/v1/categories/{uuid}", uuid)
                        .contentType(APPLICATION_JSON)
                        .content("""
                                {
                                  "categoryDescription": "Premium coffee drinks"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.categoryDescription").value("Premium coffee drinks"));

        mockMvc.perform(delete("/api/v1/categories/{uuid}", uuid))
                .andExpect(status().isNoContent());
    }

    @Test
    void invalidCategoryCreateReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/v1/categories")
                        .contentType(APPLICATION_JSON)
                        .content("""
                                {
                                  "categoryName": "",
                                  "categoryDescription": ""
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Provided data is invalid"));
    }
}
