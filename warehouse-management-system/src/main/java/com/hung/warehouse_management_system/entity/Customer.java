package com.hung.warehouse_management_system.entity;

import com.hung.warehouse_management_system.enums.CommonStatus;
import com.hung.warehouse_management_system.enums.CustomerType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name="customers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    @Column(name="business_name", nullable = false)
    private String businessName;

    @Column(name="contact_person")
    private String contactPerson;

    private String phone;

    @Column(unique = true)
    private String email;

    private String address;

    @Enumerated(EnumType.STRING)
    @Column(name="customer_type")
    private CustomerType customerType;

    @Enumerated(EnumType.STRING)
    private CommonStatus status;

    @Column(name="created_at")
    @CreationTimestamp
    private LocalDateTime createdAt;
}
