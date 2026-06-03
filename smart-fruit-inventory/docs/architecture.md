# Architecture — Smart Fruit Inventory

## Overview

Smart Fruit Inventory là hệ thống quản lý kho hàng trái cây, xử lý toàn bộ vòng đời của hàng hóa từ nhập kho, quản lý lô hàng (batch), đến xuất kho. Hệ thống theo dõi tồn kho theo lô (batch tracking) để đảm bảo nguyên tắc FEFO (First Expired, First Out).

Kiến trúc: **Layered Architecture** (Controller → Service → Repository).

---

## Tech Stack

| Thành phần       | Công nghệ                        |
|------------------|----------------------------------|
| Language         | Java 21                          |
| Framework        | Spring Boot 3.x                  |
| ORM              | Spring Data JPA / Hibernate      |
| Database         | MySQL / PostgreSQL                |
| Security         | Spring Security + JWT            |
| Build tool       | Maven                            |
| Mapping          | MapStruct (`mapper/`)            |

---

## Package Structure

```
com.hung.smart_fruit_inventory/
├── config/         ← Cấu hình Spring (Security, CORS, Bean...)
├── controller/     ← REST API, nhận và trả HTTP request
├── dto/            ← Request / Response objects
├── entity/         ← JPA Entity, map với database table
├── enums/          ← Enum dùng chung (Unit, ProductStatus, BatchStatus...)
├── exception/      ← Custom exception, GlobalExceptionHandler
├── mapper/         ← MapStruct mapper (Entity ↔ DTO)
├── repository/     ← Spring Data JPA Repository
├── security/       ← JWT filter, UserDetailsService, auth config
└── service/        ← Business logic, transaction management
```

---

## Domain Model

### Entities và quan hệ

```
Supplier ──(1:N)──► ImportReceipt ──(1:N)──► ImportDetail ──(1:1)──► Batch
                                                   │                     │
                                                   └──(N:1)──► Product ◄─┘
                                                                  │
                                              Category ──(1:N)──► │
                                              
Customer ──(1:N)──► ExportReceipt ──(1:N)──► ExportDetail
                                                   │
                                                   └──(N:1)──► Product
                                                   └──(N:1)──► Batch

Employee ──────────► ImportReceipt / ExportReceipt (người tạo phiếu)
User ──────────────► Employee (tài khoản đăng nhập)
```

### Mô tả Entity chính

**`Product`** — sản phẩm (táo, chuối, ...). Lưu tồn kho tổng (`stockQuantity`), thuộc một `Category`, có trạng thái `ProductStatus`.

**`ImportReceipt`** — phiếu nhập kho từ một `Supplier`. Một phiếu có nhiều dòng chi tiết.

**`ImportDetail`** — một dòng trong phiếu nhập: sản phẩm nào, số lượng bao nhiêu, đơn giá, hạn sử dụng. Mỗi `ImportDetail` sinh ra đúng **một** `Batch`.

**`Batch`** — lô hàng vật lý. Gắn với một `Product` và một `ImportDetail`. Lưu `remainingQuantity` (tồn còn lại) và `BatchStatus` (ACTIVE / EXPIRED / DEPLETED). Đây là đơn vị để thực hiện FEFO khi xuất hàng.

**`ExportReceipt`** — phiếu xuất kho cho `Customer`.

**`ExportDetail`** — một dòng trong phiếu xuất: xuất từ `Batch` nào, sản phẩm nào, số lượng bao nhiêu.

---

## Layered Architecture

```
┌─────────────────────────────────────────┐
│             HTTP Request                │
└──────────────────┬──────────────────────┘
                   │
┌──────────────────▼──────────────────────┐
│           Controller Layer              │
│  - Nhận request, validate input cơ bản  │
│  - Gọi Service, trả về ResponseEntity   │
│  - Dùng DTO (không expose Entity)       │
└──────────────────┬──────────────────────┘
                   │
┌──────────────────▼──────────────────────┐
│            Service Layer                │
│  - Business logic, business rule        │
│  - Quản lý @Transactional               │
│  - Dùng Mapper để convert Entity ↔ DTO  │
└──────────────────┬──────────────────────┘
                   │
┌──────────────────▼──────────────────────┐
│          Repository Layer               │
│  - Spring Data JPA                      │
│  - Custom JPQL / Native query           │
└──────────────────┬──────────────────────┘
                   │
┌──────────────────▼──────────────────────┐
│             Database                    │
│  - MySQL / PostgreSQL                   │
└─────────────────────────────────────────┘
```

---

## Security

Xác thực theo cơ chế **JWT stateless**:

1. Client gửi `POST /auth/login` với username/password.
2. Server xác thực qua `UserDetailsService`, trả về JWT token.
3. Các request tiếp theo đính kèm `Authorization: Bearer <token>`.
4. `JwtAuthenticationFilter` (trong `security/`) kiểm tra token trước khi vào Controller.

`User` liên kết với `Employee` để phân biệt tài khoản hệ thống và thông tin nhân viên thực tế.

---

## Luồng nghiệp vụ chính

### Nhập kho

```
POST /import-receipts
  → ImportReceiptController
  → ImportReceiptService
      ├── Tạo ImportReceipt (gắn Supplier, Employee)
      ├── Với mỗi dòng trong request:
      │     ├── Tạo ImportDetail (product, quantity, unitPrice, expiryDate)
      │     ├── Tạo Batch tương ứng (batchNumber, remainingQuantity = quantity)
      │     └── Cộng quantity vào Product.stockQuantity
      └── Lưu tất cả trong một @Transactional
```

### Xuất kho (FEFO)

```
POST /export-receipts
  → ExportReceiptController
  → ExportReceiptService
      ├── Tạo ExportReceipt (gắn Customer, Employee)
      ├── Với mỗi sản phẩm cần xuất:
      │     ├── Query Batch theo product, status = ACTIVE
      │     │   ORDER BY expiryDate ASC  ← FEFO
      │     ├── Trừ dần remainingQuantity từng Batch
      │     ├── Cập nhật BatchStatus → DEPLETED nếu hết
      │     ├── Tạo ExportDetail (batch, product, quantity)
      │     └── Trừ Product.stockQuantity
      └── Lưu tất cả trong một @Transactional
```

---

## Quy ước code

**Controller** — không chứa logic, chỉ delegate xuống Service:
```java
@PostMapping
public ResponseEntity<ImportReceiptResponse> create(
        @Valid @RequestBody CreateImportReceiptRequest request) {
    return ResponseEntity.ok(importReceiptService.create(request));
}
```

**Service** — đặt `@Transactional` ở method, không ở class:
```java
@Transactional
public ImportReceiptResponse create(CreateImportReceiptRequest request) { ... }
```

**Repository** — dùng method name query khi đơn giản, JPQL khi phức tạp:
```java
// FEFO query
List<Batch> findByProductAndStatusOrderByExpiryDateAsc(Product product, BatchStatus status);
```

**DTO** — tách riêng request và response, không dùng Entity làm response:
```
dto/
├── request/
│   ├── CreateImportReceiptRequest.java
│   └── CreateExportReceiptRequest.java
└── response/
    ├── ImportReceiptResponse.java
    └── BatchResponse.java
```

**Mapper** — dùng MapStruct, không map thủ công trong Service:
```java
@Mapper(componentModel = "spring")
public interface BatchMapper {
    BatchResponse toResponse(Batch batch);
    Batch toEntity(CreateBatchRequest request);
}
```

---

## Cấu trúc bảng chính (tóm tắt)

| Table             | Khóa ngoại chính                              |
|-------------------|-----------------------------------------------|
| `products`        | `category_id`                                 |
| `import_receipts` | `supplier_id`, `employee_id`                  |
| `import_details`  | `import_id`, `product_id`                     |
| `batches`         | `import_detail_id`, `product_id`              |
| `export_receipts` | `customer_id`, `employee_id`                  |
| `export_details`  | `export_id`, `product_id`, `batch_id`         |
| `users`           | `employee_id`                                 |

---

## Các quyết định thiết kế

**Tại sao `Batch` có FK trực tiếp vào `Product`?**
Để query FEFO không cần join qua `ImportDetail`. Batch được truy vấn thường xuyên khi xuất hàng, join thêm một bảng sẽ ảnh hưởng hiệu năng.

**Tại sao `ImportDetail` và `Batch` là `@OneToOne`?**
Một dòng nhập hàng (ImportDetail) xác định đầy đủ thông tin để tạo đúng một lô vật lý (Batch): sản phẩm, số lượng, hạn sử dụng. Không có trường hợp một dòng nhập tạo ra nhiều lô khác nhau.

**Tại sao giữ `stockQuantity` trên `Product`?**
Tránh phải `SUM(remainingQuantity)` từ `Batch` mỗi khi cần kiểm tra tồn kho. Đây là denormalization có chủ ý để tối ưu read, đổi lại phải đảm bảo cập nhật đồng bộ trong cùng transaction khi nhập/xuất.