package com.hung.warehouse_management_system.service.impl;

import com.hung.warehouse_management_system.dto.product.ProductResponse;
import com.hung.warehouse_management_system.entity.Product;
import com.hung.warehouse_management_system.exception.custom.ResourceNotFoundException;
import com.hung.warehouse_management_system.mapper.ProductMapper;
import com.hung.warehouse_management_system.repository.BatchRepository;
import com.hung.warehouse_management_system.repository.CategoryRepository;
import com.hung.warehouse_management_system.repository.ProductRepository;
import com.hung.warehouse_management_system.repository.ProductStockView;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyCollection;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;
    @Mock
    private ProductMapper productMapper;
    @Mock
    private CategoryRepository categoryRepository;
    @Mock
    private BatchRepository batchRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    private static Product product(long id) {
        Product p = new Product();
        p.setProductId(id);
        return p;
    }

    private static ProductResponse response(long id) {
        ProductResponse r = new ProductResponse();
        r.setProductId(id);
        return r;
    }

    private static ProductStockView stock(long productId, String qty) {
        return new ProductStockView() {
            @Override
            public Long getProductId() {
                return productId;
            }

            @Override
            public BigDecimal getQuantity() {
                return new BigDecimal(qty);
            }
        };
    }

    @Test
    void search_sumsBatchStockForPage_andDefaultsToZero() {
        var pageable = PageRequest.of(0, 12);
        var page = new PageImpl<>(List.of(product(1), product(2)), pageable, 2);
        when(productRepository.search(eq("app"), eq(null), eq(pageable))).thenReturn(page);
        when(batchRepository.sumAvailableByProductIds(anyCollection(), any(LocalDate.class)))
                .thenReturn(List.of(stock(1, "30.00"), stock(1, "20.00")));
        when(productMapper.toResponse(any(Product.class)))
                .thenAnswer(inv -> response(((Product) inv.getArgument(0)).getProductId()));

        var result = productService.search("  app ", null, pageable);

        assertThat(result.totalElements()).isEqualTo(2);
        assertThat(result.content()).extracting(ProductResponse::getStockQuantity)
                .containsExactly(new BigDecimal("50.00"), BigDecimal.ZERO);
    }

    @Test
    void search_emptyPage_skipsStockQuery() {
        var pageable = PageRequest.of(0, 12);
        when(productRepository.search(eq(""), eq(null), eq(pageable)))
                .thenReturn(new PageImpl<>(List.of(), pageable, 0));

        var result = productService.search(null, null, pageable);

        assertThat(result.content()).isEmpty();
        verify(batchRepository, never()).sumAvailableByProductIds(anyCollection(), any());
    }

    @Test
    void getById_returnsStockFromBatches() {
        when(productRepository.findByIdWithCategory(7L)).thenReturn(Optional.of(product(7)));
        when(batchRepository.sumAvailableByProductIds(anyCollection(), any(LocalDate.class)))
                .thenReturn(List.of(stock(7, "12.50")));
        when(productMapper.toResponse(any(Product.class))).thenReturn(response(7));

        ProductResponse result = productService.getById(7L);

        assertThat(result.getStockQuantity()).isEqualByComparingTo("12.50");
    }

    @Test
    void getById_notFound_throws() {
        when(productRepository.findByIdWithCategory(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productService.getById(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
