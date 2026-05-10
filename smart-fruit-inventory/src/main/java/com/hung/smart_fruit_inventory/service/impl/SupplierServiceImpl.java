package com.hung.smart_fruit_inventory.service.impl;

import com.hung.smart_fruit_inventory.dto.supplier.SupplierCreateRequest;
import com.hung.smart_fruit_inventory.dto.supplier.SupplierResponse;
import com.hung.smart_fruit_inventory.dto.supplier.SupplierUpdateRequest;
import com.hung.smart_fruit_inventory.entity.Supplier;
import com.hung.smart_fruit_inventory.enums.CommonStatus;
import com.hung.smart_fruit_inventory.exception.custom.ResourceNotFoundException;
import com.hung.smart_fruit_inventory.mapper.SupplierMapper;
import com.hung.smart_fruit_inventory.repository.SupplierRepository;
import com.hung.smart_fruit_inventory.service.SupplierService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SupplierServiceImpl implements SupplierService {

    private final SupplierRepository repository;
    private final SupplierMapper mapper;

    @Override
    public SupplierResponse create(SupplierCreateRequest request){
        var supplier = mapper.toEntity(request);
        supplier.setStatus(CommonStatus.ACTIVE);

        supplier = repository.save(supplier);
        return mapper.toResponse(supplier);
    }

    @Override
    public List<SupplierResponse> getAll(){
        return mapper.toResponseList(repository.findAll());
    }

    @Override
    public SupplierResponse getById(Long id){
        Supplier supplier = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Supplier not found"));
        return mapper.toResponse(supplier);
    }

    public SupplierResponse update(Long id, SupplierUpdateRequest request){
        Supplier supplier = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Supplier not found"));
        mapper.updateSupplier(request, supplier);

        return mapper.toResponse(supplier);
    }

    public void delete(Long id){
        if(!repository.existsById(id)) throw new ResourceNotFoundException("Supplier not found");
        repository.deleteById(id);
    }
}
