package com.hung.smart_fruit_inventory.mapper;

import com.hung.smart_fruit_inventory.dto.importreceipt.ImportReceiptRequest;
import com.hung.smart_fruit_inventory.dto.importreceipt.ImportReceiptResponse;
import com.hung.smart_fruit_inventory.entity.ImportReceipt;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-29T09:03:01+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.2 (Oracle Corporation)"
)
@Component
public class ImportReceiptMapperImpl implements ImportReceiptMapper {

    @Override
    public ImportReceipt toEntity(ImportReceiptRequest request) {
        if ( request == null ) {
            return null;
        }

        ImportReceipt importReceipt = new ImportReceipt();

        return importReceipt;
    }

    @Override
    public ImportReceiptResponse toResponse(ImportReceipt importReceipt) {
        if ( importReceipt == null ) {
            return null;
        }

        ImportReceiptResponse importReceiptResponse = new ImportReceiptResponse();

        return importReceiptResponse;
    }

    @Override
    public void update(ImportReceiptRequest request, ImportReceipt importReceipt) {
        if ( request == null ) {
            return;
        }
    }
}
