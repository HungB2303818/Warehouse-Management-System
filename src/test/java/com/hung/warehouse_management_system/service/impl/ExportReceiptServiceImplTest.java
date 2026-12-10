package com.hung.warehouse_management_system.service.impl;

import com.hung.warehouse_management_system.dto.exportreceipt.ExportDetailResponse;
import com.hung.warehouse_management_system.dto.exportreceipt.ExportReceiptResponse;
import com.hung.warehouse_management_system.entity.Customer;
import com.hung.warehouse_management_system.entity.Employee;
import com.hung.warehouse_management_system.entity.ExportDetail;
import com.hung.warehouse_management_system.entity.ExportReceipt;
import com.hung.warehouse_management_system.entity.Product;
import com.hung.warehouse_management_system.mapper.ExportReceiptMapper;
import com.hung.warehouse_management_system.repository.BatchRepository;
import com.hung.warehouse_management_system.repository.CustomerRepository;
import com.hung.warehouse_management_system.repository.EmployeeRepository;
import com.hung.warehouse_management_system.repository.ExportBatchDetailRepository;
import com.hung.warehouse_management_system.repository.ExportDetailRepository;
import com.hung.warehouse_management_system.repository.ExportReceiptRepository;
import com.hung.warehouse_management_system.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ExportReceiptServiceImplTest {

    @Mock
    private ExportReceiptRepository exportReceiptRepo;
    @Mock
    private ExportBatchDetailRepository exportBatchDetailRepo;
    @Mock
    private ExportDetailRepository exportDetailRepo;
    @Mock
    private ExportReceiptMapper exportReceiptMapper;
    @Mock
    private BatchRepository batchRepo;
    @Mock
    private ProductRepository productRepo;
    @Mock
    private CustomerRepository customerRepo;
    @Mock
    private EmployeeRepository employeeRepo;

    @InjectMocks
    private ExportReceiptServiceImpl exportReceiptService;

    @Test
    void getAll_returnsMappedReceipts() {
        ExportReceipt receipt = sampleReceipt();
        ExportReceiptResponse response = sampleResponse();
        when(exportReceiptRepo.findAll()).thenReturn(List.of(receipt));
        when(exportReceiptMapper.toResponseList(List.of(receipt))).thenReturn(List.of(response));

        List<ExportReceiptResponse> result = exportReceiptService.getAll();

        assertThat(result).containsExactly(response);
        verify(exportReceiptRepo).findAll();
        verify(exportReceiptMapper).toResponseList(List.of(receipt));
    }

    @Test
    void getAll_isReadOnlyTransactional_andRepositoryPreFetchesAssociations() throws NoSuchMethodException {
        Transactional tx = ExportReceiptServiceImpl.class
                .getMethod("getAll")
                .getAnnotation(Transactional.class);
        assertThat(tx).isNotNull();
        assertThat(tx.readOnly()).isTrue();

        EntityGraph entityGraph = ExportReceiptRepository.class
                .getMethod("findAll")
                .getAnnotation(EntityGraph.class);
        assertThat(entityGraph).isNotNull();
        assertThat(entityGraph.attributePaths())
                .containsExactlyInAnyOrder("employee", "customer", "details", "details.product");
    }

    private ExportReceipt sampleReceipt() {
        Employee employee = new Employee();
        employee.setEmployeeId(1L);

        Customer customer = new Customer();
        customer.setCustomerId(2L);

        Product product = new Product();
        product.setProductId(3L);

        ExportReceipt receipt = new ExportReceipt();
        receipt.setExportId(1L);
        receipt.setEmployee(employee);
        receipt.setCustomer(customer);
        receipt.setTotalAmount(new BigDecimal("100.00"));
        receipt.setCreatedAt(LocalDateTime.of(2026, 12, 10, 18, 0));

        ExportDetail detail = new ExportDetail();
        detail.setId(10L);
        detail.setExportReceipt(receipt);
        detail.setProduct(product);
        detail.setQuantity(new BigDecimal("2"));
        detail.setUnitPrice(new BigDecimal("50.00"));
        detail.setSubtotal(new BigDecimal("100.00"));
        receipt.setDetails(List.of(detail));

        return receipt;
    }

    private ExportReceiptResponse sampleResponse() {
        ExportDetailResponse detailResponse = new ExportDetailResponse();
        detailResponse.setProductId(3L);
        detailResponse.setQuantity(new BigDecimal("2"));
        detailResponse.setUnitPrice(new BigDecimal("50.00"));
        detailResponse.setSubTotal(new BigDecimal("100.00"));

        ExportReceiptResponse response = new ExportReceiptResponse();
        response.setExportId(1L);
        response.setEmployeeId(1L);
        response.setCustomerId(2L);
        response.setDetails(List.of(detailResponse));
        response.setTotalAmount(new BigDecimal("100.00"));
        response.setCreatedAt(LocalDateTime.of(2026, 12, 10, 18, 0));
        return response;
    }
}
