package com.hung.smart_fruit_inventory.service.impl;

import com.hung.smart_fruit_inventory.dto.exportreceipt.ExportDetailRequest;
import com.hung.smart_fruit_inventory.dto.exportreceipt.ExportReceiptRequest;
import com.hung.smart_fruit_inventory.dto.exportreceipt.ExportReceiptResponse;
import com.hung.smart_fruit_inventory.entity.*;
import com.hung.smart_fruit_inventory.exception.custom.ResourceNotFoundException;
import com.hung.smart_fruit_inventory.mapper.ExportReceiptMapper;
import com.hung.smart_fruit_inventory.repository.*;
import com.hung.smart_fruit_inventory.service.ExportReceiptService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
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
    public ExportReceiptResponse create(ExportReceiptRequest request){
        // 1. Lấy thông tin Customer và Employee
        Customer customer = customerRepo.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
        Employee employee = employeeRepo.findById(request.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        // 2. Khởi tạo Phiếu xuất
        ExportReceipt receipt = new ExportReceipt();
        receipt.setCustomer(customer);
        receipt.setEmployee(employee);
        receipt.setCreatedAt(LocalDateTime.now());
        receipt.setTotalAmount(BigDecimal.ZERO);

        receipt = exportReceiptRepo.save(receipt);

        BigDecimal totalAmount = BigDecimal.ZERO;

        // 3. Xử lý từng sản phẩm trong yêu cầu xuất
        for (ExportDetailRequest detailRequest : request.getDetails()) {
            Product product = productRepo.findById(detailRequest.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            BigDecimal requestedQty = detailRequest.getQuantity();

            if (product.getStockQuantity().compareTo(requestedQty) < 0) {
                throw new RuntimeException("Not enough stock for product: " + product.getName());
            }

            // Tạo ExportDetail
            ExportDetail detail = new ExportDetail();
            detail.setExportReceipt(receipt);
            detail.setProduct(product);
            detail.setQuantity(requestedQty);
            detail.setUnitPrice(detailRequest.getUnitPrice());
            detail.setSubtotal(requestedQty.multiply(detailRequest.getUnitPrice()));

            detail = exportDetailRepo.save(detail);
            totalAmount = totalAmount.add(detail.getSubtotal());

            processFifoDeduction(product, detail, requestedQty);

            product.setStockQuantity(product.getStockQuantity().subtract(requestedQty));
            productRepo.save(product);
        }
        // 6. Cập nhật tổng tiền cho Phiếu xuất
        receipt.setTotalAmount(totalAmount);
        return exportReceiptMapper.toResponse(exportReceiptRepo.save(receipt));


    }
    private void processFifoDeduction(Product product, ExportDetail detail, BigDecimal requestedQty) {
        // Lấy các Batch còn hàng, sắp xếp theo hạn sử dụng tăng dần
        List<Batch> availableBatches = batchRepo.findByProduct_ProductIdAndRemainingQuantityGreaterThanOrderByExpiryDateAsc(
                product.getProductId(), BigDecimal.ZERO
        );

        BigDecimal quantityToFulfill = requestedQty;

        for (Batch batch : availableBatches) {
            if (quantityToFulfill.compareTo(BigDecimal.ZERO) <= 0) {
                break; // Đã lấy đủ hàng
            }

            BigDecimal quantityTakenFromBatch;

            // Lô hàng có đủ hoặc dư số lượng
            if (batch.getRemainingQuantity().compareTo(quantityToFulfill) >= 0) {
                quantityTakenFromBatch = quantityToFulfill;
                batch.setRemainingQuantity(batch.getRemainingQuantity().subtract(quantityToFulfill));
                quantityToFulfill = BigDecimal.ZERO;
            } else {
                // Lô hàng không đủ (lấy hết lô này và tiếp tục vòng lặp)
                quantityTakenFromBatch = batch.getRemainingQuantity();
                quantityToFulfill = quantityToFulfill.subtract(batch.getRemainingQuantity());
                batch.setRemainingQuantity(BigDecimal.ZERO);
            }

            // Lưu cập nhật lại Batch
            batchRepo.save(batch);

            // Tạo ExportBatchDetail để lưu vết
            ExportBatchDetail batchDetail = new ExportBatchDetail();
            batchDetail.setExportDetail(detail);
            batchDetail.setBatch(batch);
            batchDetail.setQuantity(quantityTakenFromBatch);

            exportBatchDetailRepo.save(batchDetail);
        }

        // Cảnh báo (tùy chọn): Nếu chạy hết các batch mà quantityToFulfill vẫn > 0
        // Nghĩa là dữ liệu bị lệch giữa Product.stock_quantity và tổng Batch.quantity
        if (quantityToFulfill.compareTo(BigDecimal.ZERO) > 0) {
            throw new RuntimeException("Data inconsistency: Not enough batch quantities to fulfill the request for product " + product.getName());
        }
    }
}
