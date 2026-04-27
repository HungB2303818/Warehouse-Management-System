package com.hung.smart_fruit_inventory.mapper;

import com.hung.smart_fruit_inventory.dto.exportreceipt.ExportDetailRequest;
import com.hung.smart_fruit_inventory.dto.exportreceipt.ExportDetailResponse;
import com.hung.smart_fruit_inventory.entity.ExportDetail;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface ExportDetailMapper {
    @Mapping(target = "product", ignore = true)
    ExportDetail toEntity(ExportDetailRequest request);

    ExportDetailResponse toResponse(ExportDetail exportDetail);

    void updateExportDetail(ExportDetailRequest request, @MappingTarget ExportDetail exportDetail);
}
