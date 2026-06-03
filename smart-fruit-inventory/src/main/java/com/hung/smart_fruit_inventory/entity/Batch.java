package com.hung.smart_fruit_inventory.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name="batches")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Batch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="batch_number", nullable = false, unique = true)
    private String batchNumber;

    @Column(name="import_date")
    private LocalDate importDate;

    @Column(name="expiry_date")
    private LocalDate expiryDate;

    private BigDecimal quantity;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="import_detail_id", nullable = false)
    private ImportDetail importDetail;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
}
