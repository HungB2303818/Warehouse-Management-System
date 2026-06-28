package com.hung.smart_fruit_inventory.controller;

import com.hung.smart_fruit_inventory.dto.importreceipt.ImportReceiptRequest;
import com.hung.smart_fruit_inventory.dto.importreceipt.ImportReceiptResponse;
import com.hung.smart_fruit_inventory.entity.ImportReceipt;
import com.hung.smart_fruit_inventory.service.ImportReceiptService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/imports")
@RequiredArgsConstructor
public class ImportReceiptController {
    private final ImportReceiptService importReceiptService;

    @PostMapping
    public ResponseEntity<ImportReceiptResponse> create(@Valid @RequestBody ImportReceiptRequest importReceiptRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(importReceiptService.create(importReceiptRequest));
    }

    @GetMapping
    public ResponseEntity<List<ImportReceiptResponse>> getAll(){
        return ResponseEntity.ok(importReceiptService.getAll());
    }

}
