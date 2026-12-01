package com.hung.warehouse_management_system.mapper;

import com.hung.warehouse_management_system.dto.importreceipt.ImportReceiptRequest;
import com.hung.warehouse_management_system.dto.importreceipt.ImportReceiptResponse;
import com.hung.warehouse_management_system.entity.ImportReceipt;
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

    @Mapping(target = "employeeName", source = "employee.fullName")
    @Mapping(target = "supplierName", source = "supplier.supplierName")
    ImportReceiptResponse toResponse(ImportReceipt importReceipt);

    @Mapping(target = "employeeName", source = "employee.fullName")
    @Mapping(target = "supplierName", source = "supplier.supplierName")
    List<ImportReceiptResponse> toResponseList(List<ImportReceipt> importReceipts);

    @Mapping(target="employee", ignore = true)
    @Mapping(target="supplier", ignore = true)
    void update(ImportReceiptRequest request, @MappingTarget ImportReceipt importReceipt);
}
