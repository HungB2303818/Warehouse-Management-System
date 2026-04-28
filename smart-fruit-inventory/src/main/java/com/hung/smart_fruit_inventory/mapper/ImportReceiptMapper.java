package com.hung.smart_fruit_inventory.mapper;

import com.hung.smart_fruit_inventory.dto.importreceipt.ImportReceiptRequest;
import com.hung.smart_fruit_inventory.dto.importreceipt.ImportReceiptResponse;
import com.hung.smart_fruit_inventory.entity.ImportReceipt;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
        componentModel = "spring",
        uses = {ImportDetailMapper.class},
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface ImportReceiptMapper {
    ImportReceipt toEntity(ImportReceiptRequest request);
    ImportReceiptResponse toResponse(ImportReceipt importReceipt);
    void update(ImportReceiptRequest request, @MappingTarget ImportReceipt importReceipt);
}
