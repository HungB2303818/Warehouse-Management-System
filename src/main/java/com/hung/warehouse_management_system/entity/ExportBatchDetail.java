package com.hung.warehouse_management_system.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "export_batch_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExportBatchDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch =  FetchType.LAZY)
    @JoinColumn(name = "batch_id", nullable = false)
    private Batch batch;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "export_detail_id",nullable = false)
    private ExportDetail exportDetail;

    private BigDecimal quantity;

}
