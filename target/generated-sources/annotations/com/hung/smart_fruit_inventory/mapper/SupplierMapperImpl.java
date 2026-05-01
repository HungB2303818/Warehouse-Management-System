package com.hung.smart_fruit_inventory.mapper;

import com.hung.smart_fruit_inventory.dto.supplier.SupplierCreateRequest;
import com.hung.smart_fruit_inventory.dto.supplier.SupplierResponse;
import com.hung.smart_fruit_inventory.dto.supplier.SupplierUpdateRequest;
import com.hung.smart_fruit_inventory.entity.Supplier;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-29T09:03:01+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.2 (Oracle Corporation)"
)
@Component
public class SupplierMapperImpl implements SupplierMapper {

    @Override
    public Supplier toEntity(SupplierCreateRequest request) {
        if ( request == null ) {
            return null;
        }

        Supplier supplier = new Supplier();

        return supplier;
    }

    @Override
    public SupplierResponse toResponse(Supplier supplier) {
        if ( supplier == null ) {
            return null;
        }

        SupplierResponse supplierResponse = new SupplierResponse();

        return supplierResponse;
    }

    @Override
    public void updateSupplier(SupplierUpdateRequest request, Supplier supplier) {
        if ( request == null ) {
            return;
        }
    }
}
