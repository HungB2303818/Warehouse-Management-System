package com.hung.smart_fruit_inventory.mapper;

import com.hung.smart_fruit_inventory.dto.importreceipt.ImportReceiptRequest;
import com.hung.smart_fruit_inventory.dto.importreceipt.ImportReceiptResponse;
import com.hung.smart_fruit_inventory.entity.ImportReceipt;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
        componentModel = "spring",
        uses = {ImportDetailMapper.class},
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface ImportReceiptMapper {

    @Mapping(target = "employee", ignore = true)
    @Mapping(target = "supplier", ignore = true)
    @Mapping(target = "importId", ignore = true)
    @Mapping(target = "totalAmount", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    ImportReceipt toEntity(ImportReceiptRequest request);

    @Mapping(target = "employeeId", source = "employee.employeeId")
    @Mapping(target = "supplierId", ignore = true)
    ImportReceiptResponse toResponse(ImportReceipt importReceipt);

    @Mapping(target = "employee", ignore = true)
    @Mapping(target = "supplier", ignore = true)
    void update(ImportReceiptRequest request, @MappingTarget ImportReceipt importReceipt);
}
