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

    @Column(name="batch_number")
    private String batchNumber;

    private LocalDate importDate;

    private LocalDate expiryDate;

    private BigDecimal quantity;

    @OneToOne
    @JoinColumn(name="id", nullable = false)
    private ImportDetail importDetail;
}
