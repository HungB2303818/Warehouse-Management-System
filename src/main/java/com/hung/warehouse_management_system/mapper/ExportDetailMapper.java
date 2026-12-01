package com.hung.warehouse_management_system.mapper;

import com.hung.warehouse_management_system.dto.exportreceipt.ExportDetailRequest;
import com.hung.warehouse_management_system.dto.exportreceipt.ExportDetailResponse;
import com.hung.warehouse_management_system.entity.ExportDetail;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface ExportDetailMapper {
    ExportDetail toEntity(ExportDetailRequest request);

    @Mapping(target = "productId", source = "product.productId")
    ExportDetailResponse toResponse(ExportDetail exportDetail);

    void updateExportDetail(ExportDetailRequest request, @MappingTarget ExportDetail exportDetail);
}
