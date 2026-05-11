package com.hung.smart_fruit_inventory.controller;

import com.hung.smart_fruit_inventory.dto.supplier.SupplierCreateRequest;
import com.hung.smart_fruit_inventory.dto.supplier.SupplierResponse;
import com.hung.smart_fruit_inventory.dto.supplier.SupplierUpdateRequest;
import com.hung.smart_fruit_inventory.service.SupplierService;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/suppliers")
@RequiredArgsConstructor
public class SupplierController {

    private final SupplierService supplierService;

    @PostMapping
    public ResponseEntity<SupplierResponse> create(@RequestBody @Valid SupplierCreateRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(supplierService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<SupplierResponse>> getAll(){
        return ResponseEntity.ok(supplierService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SupplierResponse> getById(@PathVariable Long id){
        return ResponseEntity.ok(supplierService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SupplierResponse> update(@PathVariable Long id, @RequestBody @Valid SupplierUpdateRequest request){
        return ResponseEntity.ok(supplierService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        supplierService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
