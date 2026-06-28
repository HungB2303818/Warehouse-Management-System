package com.hung.warehouse_management_system.mapper;

import com.hung.warehouse_management_system.dto.batch.BatchResponse;
import com.hung.warehouse_management_system.dto.batch.BatchSummaryResponse;
import com.hung.warehouse_management_system.entity.Batch;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface BatchMapper {

    @Mapping(target = "productId", source = "product.productId")
    @Mapping(target = "productName", source = "product.name")
    @Mapping(target = "importDetailId", source = "importDetail.id")
    BatchResponse toResponse(Batch batch);

    List<BatchResponse> toResponseList(List<Batch> batches);

    BatchSummaryResponse toSummaryResponse(Batch batch);
}
