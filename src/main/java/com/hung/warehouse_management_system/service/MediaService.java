package com.hung.warehouse_management_system.service;

import com.hung.warehouse_management_system.dto.media.CloudinarySignatureResponse;

public interface MediaService {
    CloudinarySignatureResponse createUploadSignature();

    void validateImageUrl(String imageUrl);

    void deleteImage(String publicId);
}
