package com.hung.smart_fruit_inventory.mapper;

import com.hung.smart_fruit_inventory.dto.exportbatchdetail.ExportBatchDetailResponse;
import com.hung.smart_fruit_inventory.entity.ExportBatchDetail;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface ExportBatchDetailMapper {

    @Mapping(target = "batchId", source = "batch.id")
    @Mapping(target = "exportDetailId", source = "exportDetail.id")
    ExportBatchDetailResponse toResponse(ExportBatchDetail exportBatchDetail);
    List<ExportBatchDetailResponse> toResponseList(List<ExportBatchDetail> exportBatchDetails);
}
