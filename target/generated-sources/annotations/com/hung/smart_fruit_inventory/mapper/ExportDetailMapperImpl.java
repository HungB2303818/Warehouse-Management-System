package com.hung.smart_fruit_inventory.mapper;

import com.hung.smart_fruit_inventory.dto.exportreceipt.ExportDetailRequest;
import com.hung.smart_fruit_inventory.dto.exportreceipt.ExportDetailResponse;
import com.hung.smart_fruit_inventory.entity.ExportDetail;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-29T09:03:01+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.2 (Oracle Corporation)"
)
@Component
public class ExportDetailMapperImpl implements ExportDetailMapper {

    @Override
    public ExportDetail toEntity(ExportDetailRequest request) {
        if ( request == null ) {
            return null;
        }

        ExportDetail exportDetail = new ExportDetail();

        return exportDetail;
    }

    @Override
    public ExportDetailResponse toResponse(ExportDetail exportDetail) {
        if ( exportDetail == null ) {
            return null;
        }

        ExportDetailResponse exportDetailResponse = new ExportDetailResponse();

        return exportDetailResponse;
    }

    @Override
    public void updateExportDetail(ExportDetailRequest request, ExportDetail exportDetail) {
        if ( request == null ) {
            return;
        }
    }
}
