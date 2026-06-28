package com.hung.warehouse_management_system.mapper;

import com.hung.warehouse_management_system.dto.importreceipt.ImportDetailRequest;
import com.hung.warehouse_management_system.dto.importreceipt.ImportDetailResponse;
import com.hung.warehouse_management_system.entity.ImportDetail;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface ImportDetailMapper {

    @Mapping(target = "product.productId", source="productId")
    @Mapping(target = "subtotal", ignore = true)
    ImportDetail toEntity(ImportDetailRequest request);

    @Mapping(target = "productName", source = "product.name")
    ImportDetailResponse toResponse(ImportDetail entity);

    List<ImportDetail> toResponseList(List<ImportDetailResponse> importDetailResponseList);

    @Mapping(target = "importReceipt", ignore = true)
    @Mapping(target = "product", ignore = true)
    void updateImportDetail(
            ImportDetailRequest request,
            @MappingTarget ImportDetail entity
    );
}
