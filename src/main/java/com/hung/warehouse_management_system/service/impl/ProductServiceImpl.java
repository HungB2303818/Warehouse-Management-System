package com.hung.warehouse_management_system.service.impl;

import com.hung.warehouse_management_system.dto.common.PageResponse;
import com.hung.warehouse_management_system.dto.product.ProductCreateRequest;
import com.hung.warehouse_management_system.dto.product.ProductResponse;
import com.hung.warehouse_management_system.dto.product.ProductUpdateRequest;
import com.hung.warehouse_management_system.entity.Category;
import com.hung.warehouse_management_system.entity.Product;
import com.hung.warehouse_management_system.enums.ProductStatus;
import com.hung.warehouse_management_system.exception.custom.DuplicateResourceException;
import com.hung.warehouse_management_system.exception.custom.ResourceNotFoundException;
import com.hung.warehouse_management_system.mapper.ProductMapper;
import com.hung.warehouse_management_system.repository.BatchRepository;
import com.hung.warehouse_management_system.repository.CategoryRepository;
import com.hung.warehouse_management_system.repository.ProductRepository;
import com.hung.warehouse_management_system.repository.ProductStockView;
import com.hung.warehouse_management_system.service.MediaService;
import com.hung.warehouse_management_system.service.ProductService;
import com.hung.warehouse_management_system.service.event.ProductImageCleanupEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final CategoryRepository categoryRepository;
    private final BatchRepository batchRepository;
    private final MediaService mediaService;
    private final ApplicationEventPublisher eventPublisher;

    @Override
    @Transactional
    public ProductResponse create(ProductCreateRequest request){
        if(productRepository.existsByName((request.getName()))){
            throw new DuplicateResourceException("product already exists");
        }

        var product = productMapper.toEntity(request);
        applyImageFields(product, request.getImageUrl(), request.getImagePublicId());
        Category category = categoryRepository.findById(request.getCategoryId()).orElseThrow(
                () -> new ResourceNotFoundException("category not found")
        );
        product.setCategory(category);
        product.setStatus(ProductStatus.ACTIVE);
        var saved = productRepository.save(product);
        return toResponseWithStock(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getAll(){
        var products = productRepository.findAllWithCategory();
        Map<Long, BigDecimal> stock = toStockMap(
                batchRepository.sumAvailableForAllProducts(LocalDate.now()));
        return products.stream().map(p -> toResponse(p, stock)).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<ProductResponse> search(String keyword, ProductStatus status, Long categoryId, Pageable pageable){
        String normalized = keyword == null ? "" : keyword.trim();
        var page = productRepository.search(normalized, status, categoryId, pageable);

        // One aggregate query for the whole page (no N+1)
        List<Long> ids = page.getContent().stream().map(Product::getProductId).toList();
        Map<Long, BigDecimal> stock = ids.isEmpty()
                ? Map.of()
                : toStockMap(batchRepository.sumAvailableByProductIds(ids, LocalDate.now()));

        return PageResponse.from(page, p -> toResponse(p, stock));
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getById(Long id){
        var product = productRepository.findByIdWithCategory(id).orElseThrow(()-> new ResourceNotFoundException("Can't find product"));
        return toResponseWithStock(product);
    }

    @Override
    @Transactional
    public ProductResponse update(Long id, ProductUpdateRequest request){
        var product = productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Can't find product"));
        String previousPublicId = product.getImagePublicId();

        productMapper.updateProduct(request, product);
        if (request.getImageUrl() != null) {
            applyImageFields(product, request.getImageUrl(), request.getImagePublicId());
            publishCleanupIfReplaced(previousPublicId, product.getImagePublicId());
        }

        //hibernate dirty checking nên không cần save nữa
        return toResponseWithStock(product);
    }

    @Override
    @Transactional
    public void delete(Long id){
        var product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Can't find product"));
        String publicId = product.getImagePublicId();
        productRepository.delete(product);
        publishCleanupIfReplaced(publicId, null);
    }

    private void applyImageFields(Product product, String rawImageUrl, String rawPublicId) {
        String normalizedUrl = normalizeBlankToNull(rawImageUrl);
        if (normalizedUrl == null) {
            product.setImageUrl(null);
            product.setImagePublicId(null);
            return;
        }
        mediaService.validateImageUrl(normalizedUrl);
        product.setImageUrl(normalizedUrl);
        product.setImagePublicId(normalizeBlankToNull(rawPublicId));
    }

    private void publishCleanupIfReplaced(String previousPublicId, String currentPublicId) {
        if (previousPublicId != null && !previousPublicId.isBlank() && !previousPublicId.equals(currentPublicId)) {
            eventPublisher.publishEvent(new ProductImageCleanupEvent(previousPublicId));
        }
    }

    private static String normalizeBlankToNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }

    // ---- stock is derived from batches (single source of truth), never stored on Product ----

    private ProductResponse toResponseWithStock(Product product) {
        Map<Long, BigDecimal> stock = toStockMap(
                batchRepository.sumAvailableByProductIds(List.of(product.getProductId()), LocalDate.now()));
        return toResponse(product, stock);
    }

    private ProductResponse toResponse(Product product, Map<Long, BigDecimal> stock) {
        ProductResponse response = productMapper.toResponse(product);
        response.setStockQuantity(stock.getOrDefault(product.getProductId(), BigDecimal.ZERO));
        return response;
    }

    private Map<Long, BigDecimal> toStockMap(List<ProductStockView> views) {
        return views.stream().collect(Collectors.toMap(
                ProductStockView::getProductId,
                ProductStockView::getQuantity,
                BigDecimal::add,
                HashMap::new));
    }
}
