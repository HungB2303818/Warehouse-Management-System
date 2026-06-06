package com.hung.smart_fruit_inventory.controller;

import com.hung.smart_fruit_inventory.dto.batch.BatchResponse;
import com.hung.smart_fruit_inventory.service.BatchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/batches")
@RequiredArgsConstructor
public class BatchController {

    private final BatchService batchService;

    @GetMapping("/{id}")
    public ResponseEntity<List<BatchResponse>> getByProductId(Long productId){
        return ResponseEntity.ok(batchService.getBatchByProductId(productId));
    }

    @GetMapping
    public ResponseEntity<List<BatchResponse>> getAll(){
        return ResponseEntity.ok(batchService.getAll());
    }
}
