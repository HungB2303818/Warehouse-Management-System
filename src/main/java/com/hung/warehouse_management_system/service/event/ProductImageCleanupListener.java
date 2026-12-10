package com.hung.warehouse_management_system.service.event;

import com.hung.warehouse_management_system.service.MediaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class ProductImageCleanupListener {

    private final MediaService mediaService;

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onProductImageCleanup(ProductImageCleanupEvent event) {
        if (event.publicId() != null && !event.publicId().isBlank()) {
            mediaService.deleteImage(event.publicId());
        }
    }
}
