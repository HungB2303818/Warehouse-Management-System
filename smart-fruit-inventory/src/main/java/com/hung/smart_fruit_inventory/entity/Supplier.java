package com.hung.smart_fruit_inventory.entity;

import com.hung.smart_fruit_inventory.enums.CommonStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name="suppliers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Supplier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="supplier_id", unique = true)
    private Long supplierId;

    @Column(name="supplier_name", nullable = false)
    private String supplierName;

    @Column(nullable = false, unique = true)
    private String phone;

    @Column(nullable = false, unique = true)
    private String email;

    private String address;

    @Enumerated(EnumType.STRING)
    private CommonStatus status;

    @OneToMany(mappedBy = "supplier", fetch = FetchType.LAZY)
    private List<ImportReceipt> importReceipts;
}
