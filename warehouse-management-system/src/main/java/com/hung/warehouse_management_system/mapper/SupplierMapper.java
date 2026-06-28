package com.hung.warehouse_management_system.mapper;

import com.hung.warehouse_management_system.dto.supplier.SupplierCreateRequest;
import com.hung.warehouse_management_system.dto.supplier.SupplierResponse;
import com.hung.warehouse_management_system.dto.supplier.SupplierUpdateRequest;
import com.hung.warehouse_management_system.entity.Supplier;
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
