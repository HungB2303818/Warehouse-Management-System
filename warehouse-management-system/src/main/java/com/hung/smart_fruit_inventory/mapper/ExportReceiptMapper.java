package com.hung.smart_fruit_inventory.mapper;

import com.hung.smart_fruit_inventory.dto.exportreceipt.ExportReceiptRequest;
import com.hung.smart_fruit_inventory.dto.exportreceipt.ExportReceiptResponse;
import com.hung.smart_fruit_inventory.entity.ExportReceipt;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
        componentModel = "spring",
        uses = {ExportDetailMapper.class},
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface ExportReceiptMapper {
    @Mapping(target = "exportId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "employee", ignore = true)
    @Mapping(target = "customer", ignore = true)
    @Mapping(target = "totalAmount", ignore = true)
    ExportReceipt toEntity(ExportReceiptRequest request);

    @Mapping(source="exportId", target="exportId" )
    @Mapping(source="employee.employeeId", target="employeeId")
    @Mapping(source="customer.customerId", target="customerId")
    ExportReceiptResponse toResponse(ExportReceipt exportReceipt);

    void updateExportReceipt(ExportReceiptRequest request, @MappingTarget ExportReceipt exportReceipt);
}
