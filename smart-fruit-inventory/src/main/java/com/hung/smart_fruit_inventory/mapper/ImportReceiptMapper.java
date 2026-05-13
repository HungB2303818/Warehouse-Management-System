package com.hung.smart_fruit_inventory.mapper;

import com.hung.smart_fruit_inventory.dto.importreceipt.ImportReceiptRequest;
import com.hung.smart_fruit_inventory.dto.importreceipt.ImportReceiptResponse;
import com.hung.smart_fruit_inventory.entity.ImportReceipt;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(
        componentModel = "spring",
        uses = {ImportDetailMapper.class},
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface ImportReceiptMapper {

    @Mapping(target = "employee.employeeId", source="employeeId")
    @Mapping(target = "supplier.supplierId", source="supplierId")
    ImportReceipt toEntity(ImportReceiptRequest request);

    @Mapping(target = "employeeId", source = "employee.employeeId")
    @Mapping(target = "supplierId", source = "supplier.supplierId")
    ImportReceiptResponse toResponse(ImportReceipt importReceipt);

    @Mapping(target = "employeeId", source = "employee.employeeId")
    @Mapping(target = "supplierId", source = "supplier.supplierId")
    List<ImportReceiptResponse> toResponseList(List<ImportReceipt> importReceipts);

    @Mapping(target="employee", ignore = true)
    @Mapping(target="supplier", ignore = true)
    void update(ImportReceiptRequest request, @MappingTarget ImportReceipt importReceipt);
}
