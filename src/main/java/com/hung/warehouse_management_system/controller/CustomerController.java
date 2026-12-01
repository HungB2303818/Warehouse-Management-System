package com.hung.warehouse_management_system.controller;

import com.hung.warehouse_management_system.dto.customer.CustomerCreateRequest;
import com.hung.warehouse_management_system.dto.customer.CustomerResponse;
import com.hung.warehouse_management_system.dto.customer.CustomerUpdateRequest;
import com.hung.warehouse_management_system.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity<CustomerResponse> create(@Valid @RequestBody CustomerCreateRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(customerService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<CustomerResponse>> getAll(){
        return ResponseEntity.ok(customerService.getAll());
    }

    @GetMapping("/contact-person")
    public ResponseEntity<List<CustomerResponse>> getByContactPerson(@RequestParam("name") String contactPerson){
        return ResponseEntity.ok(customerService.getByContactPerson(contactPerson));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponse> update(@PathVariable Long id, @Valid @RequestBody CustomerUpdateRequest request){
        return ResponseEntity.ok(customerService.update(id,request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){

        customerService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
