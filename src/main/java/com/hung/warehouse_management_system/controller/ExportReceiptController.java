package com.hung.warehouse_management_system.controller;

import com.hung.warehouse_management_system.dto.exportreceipt.ExportReceiptRequest;
import com.hung.warehouse_management_system.dto.exportreceipt.ExportReceiptResponse;
import com.hung.warehouse_management_system.service.ExportReceiptService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exports")
@RequiredArgsConstructor
public class ExportReceiptController {

    private final ExportReceiptService exportReceiptService;

    @PostMapping
    public ResponseEntity<ExportReceiptResponse> create(@Valid @RequestBody ExportReceiptRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(exportReceiptService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<ExportReceiptResponse>> getAll(){
        return ResponseEntity.ok(exportReceiptService.getAll());
    }
}
