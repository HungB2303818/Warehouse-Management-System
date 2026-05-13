package com.hung.smart_fruit_inventory.mapper;

import com.hung.smart_fruit_inventory.dto.importreceipt.ImportDetailRequest;
import com.hung.smart_fruit_inventory.dto.importreceipt.ImportDetailResponse;
import com.hung.smart_fruit_inventory.entity.ImportDetail;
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

    @Mapping(target = "importReceipt.importId", source="importId")
    @Mapping(target = "product.productId", source="productId")
    @Mapping(target = "subtotal", ignore = true)
    ImportDetail toEntity(ImportDetailRequest request);

    @Mapping(target = "importId", source="importReceipt.importId")
    @Mapping(target = "productId", source = "product.productId")
    ImportDetailResponse toResponse(ImportDetail entity);

    @Mapping(target = "importId", source="importReceipt.importId")
    @Mapping(target = "productId", source = "product.productId")
    List<ImportDetailResponse> toResponseList(List<ImportDetailResponse> importDetailResponseList);

    @Mapping(target = "importReceipt", ignore = true)
    @Mapping(target = "product", ignore = true)
    void updateImportDetail(
            ImportDetailRequest request,
            @MappingTarget ImportDetail entity
    );
}
