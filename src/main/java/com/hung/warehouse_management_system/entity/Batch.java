package com.hung.warehouse_management_system.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name="batches")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Batch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="batch_number", nullable = false, unique = true)
    private String batchNumber;

    @Column(name="import_date")
    private LocalDateTime importDate;

    @Column(name="expiry_date")
    private LocalDate expiryDate;

    @Column(name = "remaining_quantity")
    private BigDecimal remainingQuantity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="import_detail_id", nullable = false)
    private ImportDetail importDetail;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @OneToMany(mappedBy = "batch", cascade = CascadeType.ALL)
    private List<ExportBatchDetail> exportBatchDetail;
}
