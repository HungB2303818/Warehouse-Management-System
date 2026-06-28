package com.hung.warehouse_management_system.service.impl;

import com.hung.warehouse_management_system.dto.supplier.SupplierCreateRequest;
import com.hung.warehouse_management_system.dto.supplier.SupplierResponse;
import com.hung.warehouse_management_system.dto.supplier.SupplierUpdateRequest;
import com.hung.warehouse_management_system.entity.Supplier;
import com.hung.warehouse_management_system.enums.CommonStatus;
import com.hung.warehouse_management_system.exception.custom.ResourceNotFoundException;
import com.hung.warehouse_management_system.mapper.SupplierMapper;
import com.hung.warehouse_management_system.repository.SupplierRepository;
import com.hung.warehouse_management_system.service.SupplierService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SupplierServiceImpl implements SupplierService {

    private final SupplierRepository repository;
    private final SupplierMapper supplierMapper;

    @Override
    public SupplierResponse create(SupplierCreateRequest request){
        var supplier = supplierMapper.toEntity(request);
        supplier.setStatus(CommonStatus.ACTIVE);

        supplier = repository.save(supplier);
        return supplierMapper.toResponse(supplier);
    }

    @Override
    public List<SupplierResponse> getAll(){
        return supplierMapper.toResponseList(repository.findAll());
    }

    @Override
    public SupplierResponse getById(Long id){
        Supplier supplier = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Supplier not found"));
        return supplierMapper.toResponse(supplier);
    }

    public SupplierResponse update(Long id, SupplierUpdateRequest request){
        Supplier supplier = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Supplier not found"));
        supplierMapper.updateSupplier(request, supplier);

        return supplierMapper.toResponse(supplier);
    }

    public void delete(Long id){
        if(!repository.existsById(id)) throw new ResourceNotFoundException("Supplier not found");
        repository.deleteById(id);
    }
}
