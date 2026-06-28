package com.hung.warehouse_management_system.mapper;

import com.hung.warehouse_management_system.dto.exportreceipt.ExportReceiptRequest;
import com.hung.warehouse_management_system.dto.exportreceipt.ExportReceiptResponse;
import com.hung.warehouse_management_system.entity.ExportReceipt;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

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

    List<ExportReceiptResponse> toResponseList(List<ExportReceipt> exportReceipts);

    void updateExportReceipt(ExportReceiptRequest request, @MappingTarget ExportReceipt exportReceipt);
}
