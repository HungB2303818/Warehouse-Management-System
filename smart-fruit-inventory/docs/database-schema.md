# Database Schema Documentation

## Overview

Hệ thống quản lý nhập/xuất hàng hóa bao gồm các module: nhà cung cấp, nhân viên, khách hàng, sản phẩm, danh mục, phiếu nhập, phiếu xuất và lô hàng.

---

## Entity Relationship Summary

```
suppliers ─────────────── import_receipts ──────── import_details ──── batches
                               │                        │
employees ─────────────────────┤                        └──── products ──── categories
                               │                        │
users ──────── employees       └──── export_receipts ── export_details
                                          │
customers ────────────────────────────────┘
```

---

## Tables

### 1. `suppliers` — Nhà cung cấp

| Column | Type | Constraints | Description |
|---|---|---|---|
| `supplier_id` | INT | PRIMARY KEY | Mã nhà cung cấp |
| `supplier_name` | VARCHAR | NOT NULL | Tên nhà cung cấp |
| `address` | VARCHAR | | Địa chỉ |
| `email` | VARCHAR | | Email liên hệ |
| `phone` | VARCHAR | | Số điện thoại |
| `status` | VARCHAR | | Trạng thái (active/inactive) |

```java
@Entity
@Table(name = "suppliers")
public class Supplier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer supplierId;

    @Column(nullable = false)
    private String supplierName;

    private String address;
    private String email;
    private String phone;
    private String status;

    @OneToMany(mappedBy = "supplier")
    private List<ImportReceipt> importReceipts;
}
```

---

### 2. `users` — Tài khoản người dùng

| Column | Type | Constraints | Description |
|---|---|---|---|
| `user_id` | INT | PRIMARY KEY | Mã người dùng |
| `username` | VARCHAR | NOT NULL, UNIQUE | Tên đăng nhập |
| `email` | VARCHAR | NOT NULL, UNIQUE | Email |
| `password_hash` | VARCHAR | NOT NULL | Mật khẩu đã mã hóa |
| `role` | VARCHAR | NOT NULL | Vai trò (admin/staff/...) |
| `status` | VARCHAR | | Trạng thái tài khoản |
| `created_at` | DATETIME | | Thời gian tạo |

```java
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer userId;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String passwordHash;

    private String role;
    private String status;

    @CreatedDate
    private LocalDateTime createdAt;

    @OneToOne(mappedBy = "user")
    private Employee employee;
}
```

---

### 3. `employees` — Nhân viên

| Column | Type | Constraints | Description |
|---|---|---|---|
| `employee_id` | INT | PRIMARY KEY | Mã nhân viên |
| `user_id` | INT | FOREIGN KEY → users | Tài khoản liên kết |
| `fullname` | VARCHAR | NOT NULL | Họ và tên |
| `birthdate` | DATE | | Ngày sinh |
| `gender` | VARCHAR | | Giới tính |
| `address` | VARCHAR | | Địa chỉ |
| `phone` | VARCHAR | | Số điện thoại |

```java
@Entity
@Table(name = "employees")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer employeeId;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Column(nullable = false)
    private String fullname;

    private LocalDate birthdate;
    private String gender;
    private String address;
    private String phone;
}
```

---

### 4. `customers` — Khách hàng

| Column | Type | Constraints | Description |
|---|---|---|---|
| `customer_id` | INT | PRIMARY KEY | Mã khách hàng |
| `business_name` | VARCHAR | | Tên doanh nghiệp |
| `contact_person` | VARCHAR | | Người liên hệ |
| `customer_type` | VARCHAR | | Loại khách hàng |
| `address` | VARCHAR | | Địa chỉ |
| `email` | VARCHAR | | Email |
| `phone` | VARCHAR | | Số điện thoại |
| `status` | VARCHAR | | Trạng thái |
| `created_at` | DATETIME | | Thời gian tạo |

```java
@Entity
@Table(name = "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer customerId;

    private String businessName;
    private String contactPerson;
    private String customerType;
    private String address;
    private String email;
    private String phone;
    private String status;

    @CreatedDate
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "customer")
    private List<ExportReceipt> exportReceipts;
}
```

---

### 5. `categories` — Danh mục sản phẩm

| Column | Type | Constraints | Description |
|---|---|---|---|
| `category_id` | INT | PRIMARY KEY | Mã danh mục |
| `name` | VARCHAR | NOT NULL | Tên danh mục |
| `status` | VARCHAR | | Trạng thái |
| `created_at` | DATETIME | | Thời gian tạo |

```java
@Entity
@Table(name = "categories")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer categoryId;

    @Column(nullable = false)
    private String name;

    private String status;

    @CreatedDate
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "category")
    private List<Product> products;
}
```

---

### 6. `products` — Sản phẩm

| Column | Type | Constraints | Description |
|---|---|---|---|
| `product_id` | INT | PRIMARY KEY | Mã sản phẩm |
| `category_id` | INT | FOREIGN KEY → categories | Danh mục |
| `name` | VARCHAR | NOT NULL | Tên sản phẩm |
| `unit` | VARCHAR | | Đơn vị tính |
| `stock_quantity` | INT | DEFAULT 0 | Số lượng tồn kho |
| `status` | VARCHAR | | Trạng thái |
| `created_at` | DATETIME | | Thời gian tạo |
| `updated_at` | DATETIME | | Thời gian cập nhật |

```java
@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer productId;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @Column(nullable = false)
    private String name;

    private String unit;

    @Column(columnDefinition = "INT DEFAULT 0")
    private Integer stockQuantity;

    private String status;

    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;
}
```

---

### 7. `import_receipts` — Phiếu nhập hàng

| Column | Type | Constraints | Description |
|---|---|---|---|
| `import_id` | INT | PRIMARY KEY | Mã phiếu nhập |
| `supplier_id` | INT | FOREIGN KEY → suppliers | Nhà cung cấp |
| `employee_id` | INT | FOREIGN KEY → employees | Nhân viên xử lý |
| `total_amount` | DECIMAL | NOT NULL | Tổng giá trị |
| `created_at` | DATETIME | | Ngày nhập |

```java
@Entity
@Table(name = "import_receipts")
public class ImportReceipt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer importId;

    @ManyToOne
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

    @Column(nullable = false)
    private BigDecimal totalAmount;

    @CreatedDate
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "importReceipt")
    private List<ImportDetail> importDetails;
}
```

---

### 8. `import_details` — Chi tiết phiếu nhập

| Column | Type | Constraints | Description |
|---|---|---|---|
| `id` | INT | PRIMARY KEY | Mã chi tiết |
| `import_id` | INT | FOREIGN KEY → import_receipts | Phiếu nhập |
| `product_id` | INT | FOREIGN KEY → products | Sản phẩm |
| `quantity` | INT | NOT NULL | Số lượng |
| `unit_price` | DECIMAL | NOT NULL | Đơn giá |
| `subtotal` | DECIMAL | NOT NULL | Thành tiền |
| `expiry_date` | DATE | | Hạn sử dụng |
| `import_detail` | INT | | Tham chiếu chi tiết |

```java
@Entity
@Table(name = "import_details")
public class ImportDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "import_id")
    private ImportReceipt importReceipt;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false)
    private BigDecimal unitPrice;

    @Column(nullable = false)
    private BigDecimal subtotal;

    private LocalDate expiryDate;

    @OneToMany(mappedBy = "importDetail")
    private List<Batch> batches;
}
```

---

### 9. `batches` — Lô hàng

| Column | Type | Constraints | Description |
|---|---|---|---|
| `id` | INT | PRIMARY KEY | Mã lô hàng |
| `import_detail_id` | INT | FOREIGN KEY → import_details | Chi tiết nhập |
| `product_id` | INT | FOREIGN KEY → products | Sản phẩm |
| `batch_number` | VARCHAR | NOT NULL | Số lô |
| `quantity` | INT | NOT NULL | Số lượng |
| `import_date` | DATETIME | | Ngày nhập |
| `expiry_date` | DATETIME | | Hạn sử dụng |

```java
@Entity
@Table(name = "batches")
public class Batch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "import_detail_id")
    private ImportDetail importDetail;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @Column(nullable = false)
    private String batchNumber;

    @Column(nullable = false)
    private Integer quantity;

    private LocalDateTime importDate;
    private LocalDateTime expiryDate;
}
```

---

### 10. `export_receipts` — Phiếu xuất hàng

| Column | Type | Constraints | Description |
|---|---|---|---|
| `export_id` | INT | PRIMARY KEY | Mã phiếu xuất |
| `customer_id` | INT | FOREIGN KEY → customers | Khách hàng |
| `employee_id` | INT | FOREIGN KEY → employees | Nhân viên xử lý |
| `total_amount` | DECIMAL | NOT NULL | Tổng giá trị |
| `created_at` | DATETIME | | Ngày xuất |

```java
@Entity
@Table(name = "export_receipts")
public class ExportReceipt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer exportId;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

    @Column(nullable = false)
    private BigDecimal totalAmount;

    @CreatedDate
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "exportReceipt")
    private List<ExportDetail> exportDetails;
}
```

---

### 11. `export_details` — Chi tiết phiếu xuất

| Column | Type | Constraints | Description |
|---|---|---|---|
| `id` | INT | PRIMARY KEY | Mã chi tiết |
| `export_id` | INT | FOREIGN KEY → export_receipts | Phiếu xuất |
| `product_id` | INT | FOREIGN KEY → products | Sản phẩm |
| `quantity` | INT | NOT NULL | Số lượng |
| `unit_price` | DECIMAL | NOT NULL | Đơn giá |
| `subtotal` | DECIMAL | NOT NULL | Thành tiền |
| `export_detail` | INT | | Tham chiếu chi tiết |

```java
@Entity
@Table(name = "export_details")
public class ExportDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "export_id")
    private ExportReceipt exportReceipt;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false)
    private BigDecimal unitPrice;

    @Column(nullable = false)
    private BigDecimal subtotal;
}
```

---

## Relationships Summary

| Quan hệ | Loại | Mô tả |
|---|---|---|
| `users` → `employees` | 1–1 | Mỗi nhân viên có một tài khoản |
| `employees` → `import_receipts` | 1–N | Nhân viên tạo nhiều phiếu nhập |
| `employees` → `export_receipts` | 1–N | Nhân viên tạo nhiều phiếu xuất |
| `suppliers` → `import_receipts` | 1–N | Nhà cung cấp có nhiều phiếu nhập |
| `customers` → `export_receipts` | 1–N | Khách hàng có nhiều phiếu xuất |
| `categories` → `products` | 1–N | Danh mục chứa nhiều sản phẩm |
| `import_receipts` → `import_details` | 1–N | Phiếu nhập có nhiều dòng chi tiết |
| `export_receipts` → `export_details` | 1–N | Phiếu xuất có nhiều dòng chi tiết |
| `import_details` → `batches` | 1–N | Mỗi dòng nhập tạo ra một hoặc nhiều lô |
| `products` → `import_details` | 1–N | Sản phẩm xuất hiện trong nhiều dòng nhập |
| `products` → `export_details` | 1–N | Sản phẩm xuất hiện trong nhiều dòng xuất |
| `products` → `batches` | 1–N | Sản phẩm có nhiều lô hàng |