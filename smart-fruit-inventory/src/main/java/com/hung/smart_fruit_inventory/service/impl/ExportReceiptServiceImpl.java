package com.hung.smart_fruit_inventory.service.impl;

import com.hung.smart_fruit_inventory.dto.exportreceipt.ExportReceiptRequest;
import com.hung.smart_fruit_inventory.dto.exportreceipt.ExportReceiptResponse;
import com.hung.smart_fruit_inventory.repository.*;
import com.hung.smart_fruit_inventory.service.ExportReceiptService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ExportReceiptServiceImpl implements ExportReceiptService {

    private final ExportReceiptRepository exportReceiptRepo;
    private final ExportBatchDetailRepository exportBatchDetailRepo;
    private final ExportDetailRepository exportDetailRepo;
    private final BatchRepository batchRepo;
    private final ProductRepository productRepo;
    private final CustomerRepository customerRepo;
    private final EmployeeRepository employeeRepo;

    public ExportReceiptResponse create(ExportReceiptRequest request){

    }
}
