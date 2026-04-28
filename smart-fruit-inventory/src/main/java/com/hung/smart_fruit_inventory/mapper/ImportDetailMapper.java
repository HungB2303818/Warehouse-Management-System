package com.hung.smart_fruit_inventory.mapper;

import com.hung.smart_fruit_inventory.dto.importreceipt.ImportDetailRequest;
import com.hung.smart_fruit_inventory.dto.importreceipt.ImportDetailResponse;
import com.hung.smart_fruit_inventory.entity.ImportDetail;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface ImportDetailMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "importReceipt", ignore = true)
    @Mapping(target = "product", ignore = true)
    @Mapping(target = "subtotal", ignore = true)
    ImportDetail toEntity(ImportDetailRequest request);

    ImportDetailResponse toResponse(ImportDetail entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "importReceipt", ignore = true)
    @Mapping(target = "product", ignore = true)
    @Mapping(target = "subtotal", ignore = true)
    void updateImportDetail(
            ImportDetailRequest request,
            @MappingTarget ImportDetail entity
    );
}
