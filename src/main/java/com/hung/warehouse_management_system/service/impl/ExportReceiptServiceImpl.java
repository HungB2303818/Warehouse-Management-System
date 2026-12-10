package com.hung.warehouse_management_system.service.impl;

import com.hung.warehouse_management_system.dto.exportreceipt.ExportDetailRequest;
import com.hung.warehouse_management_system.dto.exportreceipt.ExportReceiptRequest;
import com.hung.warehouse_management_system.dto.exportreceipt.ExportReceiptResponse;
import com.hung.warehouse_management_system.entity.*;
import com.hung.warehouse_management_system.exception.custom.ResourceNotFoundException;
import com.hung.warehouse_management_system.mapper.ExportReceiptMapper;
import com.hung.warehouse_management_system.repository.*;
import com.hung.warehouse_management_system.service.ExportReceiptService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExportReceiptServiceImpl implements ExportReceiptService {

    private final ExportReceiptRepository exportReceiptRepo;
    private final ExportBatchDetailRepository exportBatchDetailRepo;
    private final ExportDetailRepository exportDetailRepo;
    private final ExportReceiptMapper exportReceiptMapper;
    private final BatchRepository batchRepo;
    private final ProductRepository productRepo;
    private final CustomerRepository customerRepo;
    private final EmployeeRepository employeeRepo;

    @Transactional
    public ExportReceiptResponse create(ExportReceiptRequest request) {

        Customer customer = customerRepo.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        Employee employee = employeeRepo.findById(request.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        ExportReceipt receipt = new ExportReceipt();
        receipt.setCustomer(customer);
        receipt.setEmployee(employee);
        receipt.setCreatedAt(LocalDateTime.now());
        receipt.setTotalAmount(BigDecimal.ZERO);

        receipt = exportReceiptRepo.save(receipt);

        BigDecimal totalAmount = BigDecimal.ZERO;

        for (ExportDetailRequest detailRequest : request.getDetails()) {

            Product product = productRepo.findById(detailRequest.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

            BigDecimal requestedQty = detailRequest.getQuantity();

            ExportDetail detail = new ExportDetail();
            detail.setExportReceipt(receipt);
            detail.setProduct(product);
            detail.setQuantity(requestedQty);
            detail.setUnitPrice(detailRequest.getUnitPrice());

            BigDecimal subtotal =
                    requestedQty.multiply(detailRequest.getUnitPrice());

            detail.setSubtotal(subtotal);

            detail = exportDetailRepo.save(detail);

            receipt.getDetails().add(detail);

            processFifoDeduction(product, detail, requestedQty);

            totalAmount = totalAmount.add(subtotal);
        }

        receipt.setTotalAmount(totalAmount);

        receipt = exportReceiptRepo.save(receipt);

        return exportReceiptMapper.toResponse(receipt);
    }

    private void processFifoDeduction(
            Product product,
            ExportDetail detail,
            BigDecimal requestedQty) {

        // FEFO: only non-expired batches with stock, earliest expiry first, rows locked
        List<Batch> batches =
                batchRepo.findExportableForUpdate(product.getProductId(), LocalDate.now());
        BigDecimal remainingToDeduct = requestedQty;

        for (Batch batch : batches) {

            if (remainingToDeduct.compareTo(BigDecimal.ZERO) <= 0) {
                break;
            }

            BigDecimal available = batch.getRemainingQuantity();

            BigDecimal deducted =
                    available.min(remainingToDeduct);

            batch.setRemainingQuantity(
                    available.subtract(deducted)
            );
            ExportBatchDetail exportBatchDetail =
                    new ExportBatchDetail();

            exportBatchDetail.setBatch(batch);
            exportBatchDetail.setExportDetail(detail);
            exportBatchDetail.setQuantity(deducted);

            exportBatchDetailRepo.save(exportBatchDetail);

            remainingToDeduct =
                    remainingToDeduct.subtract(deducted);
        }
        if (remainingToDeduct.compareTo(BigDecimal.ZERO) > 0) {
            throw new RuntimeException(
                    "Not enough stock for product: " + product.getName()
            );
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<ExportReceiptResponse> getAll(){
        List<ExportReceipt> exportReceipts = exportReceiptRepo.findAll();
        return exportReceiptMapper.toResponseList(exportReceipts);
    }
}
