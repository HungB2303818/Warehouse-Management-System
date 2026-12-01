package com.hung.warehouse_management_system.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name="export_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExportDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="export_id")
    private ExportReceipt exportReceipt;

    @ManyToOne
    @JoinColumn(name="product_id")
    private Product product;

    private BigDecimal quantity;

    @Column(name="unit_price")
    private BigDecimal unitPrice;

    private BigDecimal subtotal;
}
