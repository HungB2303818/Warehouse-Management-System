package com.hung.warehouse_management_system.controller;

import com.hung.warehouse_management_system.dto.media.CloudinarySignatureResponse;
import com.hung.warehouse_management_system.exception.GlobalExceptionHandler;
import com.hung.warehouse_management_system.exception.custom.MediaNotConfiguredException;
import com.hung.warehouse_management_system.service.MediaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class MediaControllerTest {

    @Mock
    private MediaService mediaService;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(new MediaController(mediaService))
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void createUploadSignature_returnsSignaturePayload() throws Exception {
        when(mediaService.createUploadSignature()).thenReturn(
                new CloudinarySignatureResponse("abc123", 1700000000L, "key1", "demo", "warehouse/products")
        );

        mockMvc.perform(post("/api/media/upload-signature"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.signature").value("abc123"))
                .andExpect(jsonPath("$.timestamp").value(1700000000L))
                .andExpect(jsonPath("$.apiKey").value("key1"))
                .andExpect(jsonPath("$.cloudName").value("demo"))
                .andExpect(jsonPath("$.folder").value("warehouse/products"));
    }

    @Test
    void createUploadSignature_returns503_whenMediaNotConfigured() throws Exception {
        when(mediaService.createUploadSignature())
                .thenThrow(new MediaNotConfiguredException("Cloudinary is not configured"));

        mockMvc.perform(post("/api/media/upload-signature"))
                .andExpect(status().isServiceUnavailable())
                .andExpect(jsonPath("$.status").value(503));
    }
}
