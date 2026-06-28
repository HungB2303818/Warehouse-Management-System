package com.hung.warehouse_management_system.controller;

import com.hung.warehouse_management_system.dto.importreceipt.ImportReceiptRequest;
import com.hung.warehouse_management_system.dto.importreceipt.ImportReceiptResponse;
import com.hung.warehouse_management_system.service.ImportReceiptService;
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
