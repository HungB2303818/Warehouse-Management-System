package com.hung.warehouse_management_system.controller;

import com.hung.warehouse_management_system.dto.media.CloudinarySignatureResponse;
import com.hung.warehouse_management_system.service.MediaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/media")
public class MediaController {

    private final MediaService mediaService;

    @PostMapping("/upload-signature")
    public ResponseEntity<CloudinarySignatureResponse> createUploadSignature() {
        return ResponseEntity.ok(mediaService.createUploadSignature());
    }
}
