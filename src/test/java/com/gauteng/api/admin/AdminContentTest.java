package com.gauteng.api.admin;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class AdminContentTest {

    @Autowired
    private WebApplicationContext context;

    private MockMvc mvc;

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.webAppContextSetup(context)
                .apply(SecurityMockMvcConfigurers.springSecurity())
                .build();
    }

    @Test
    void updatesLegalPageAndServesItPublicly() throws Exception {
        String body = """
                [{"title":"Updated section","paragraphs":["Updated privacy text."]}]
                """;

        mvc.perform(post("/admin/pages/privacy")
                        .with(user("admin").roles("ADMIN"))
                        .with(csrf())
                        .param("slug", "privacy")
                        .param("title", "Privacy Notice Updated")
                        .param("summary", "Updated summary")
                        .param("body", body))
                .andExpect(status().isFound())
                .andExpect(redirectedUrl("/admin/pages/privacy/edit"));

        mvc.perform(get("/api/pages/privacy"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Privacy Notice Updated"))
                .andExpect(jsonPath("$.sections[0].title").value("Updated section"))
                .andExpect(jsonPath("$.sections[0].paragraphs[0]").value("Updated privacy text."));
    }

    @Test
    void createsPropertyUploadsImageAndPublishesToPublicApi() throws Exception {
        mvc.perform(post("/admin/properties")
                        .with(user("admin").roles("ADMIN"))
                        .with(csrf())
                        .param("id", "test-house-1")
                        .param("name", "Test House")
                        .param("area", "Hatfield")
                        .param("city", "Pretoria")
                        .param("description", "A test listing")
                        .param("rentSingle", "2600")
                        .param("amenities", "WiFi, Parking")
                        .param("active", "true"))
                .andExpect(status().isFound())
                .andExpect(redirectedUrl("/admin/properties/test-house-1/edit"));

        MockMultipartFile file = new MockMultipartFile(
                "file",
                "room.jpg",
                MediaType.IMAGE_JPEG_VALUE,
                "fake-image-bytes".getBytes(StandardCharsets.UTF_8));

        mvc.perform(multipart("/admin/properties/test-house-1/images")
                        .file(file)
                        .with(user("admin").roles("ADMIN"))
                        .with(csrf()))
                .andExpect(status().isFound())
                .andExpect(redirectedUrl("/admin/properties/test-house-1/edit"));

        mvc.perform(get("/api/properties/test-house-1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Test House"))
                .andExpect(jsonPath("$.description").value("A test listing"))
                .andExpect(jsonPath("$.rentSingle").value(2600))
                .andExpect(jsonPath("$.imageUrls.length()").value(1))
                .andExpect(jsonPath("$.coverImageUrl").exists());
    }
}
