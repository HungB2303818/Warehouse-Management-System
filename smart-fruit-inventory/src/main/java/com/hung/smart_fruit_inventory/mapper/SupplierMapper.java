package com.hung.smart_fruit_inventory.mapper;

import com.hung.smart_fruit_inventory.dto.supplier.SupplierCreateRequest;
import com.hung.smart_fruit_inventory.dto.supplier.SupplierResponse;
import com.hung.smart_fruit_inventory.dto.supplier.SupplierUpdateRequest;
import com.hung.smart_fruit_inventory.entity.Supplier;
import com.hung.smart_fruit_inventory.repository.SupplierRepository;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface SupplierMapper {
    Supplier toEntity(SupplierCreateRequest request);
    SupplierResponse toResponse(Supplier supplier);
    List<SupplierResponse> toResponseList(List<Supplier> suppliers);
    void updateSupplier(SupplierUpdateRequest request, @MappingTarget Supplier supplier);
}
