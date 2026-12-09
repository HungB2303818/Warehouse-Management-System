# Architecture

## 1. System Overview

Warehouse Management System là hệ thống quản lý kho hàng được xây dựng dưới dạng RESTful API.

Hệ thống hỗ trợ:

* Quản lý danh mục sản phẩm
* Quản lý sản phẩm
* Quản lý nhà cung cấp
* Quản lý khách hàng
* Quản lý nhân viên
* Quản lý tài khoản người dùng
* Quản lý phiếu nhập
* Quản lý phiếu xuất
* Quản lý lô hàng (Batch)
* Quản lý tồn kho
* Xác thực và phân quyền người dùng

Mục tiêu của hệ thống là số hóa quy trình nhập xuất kho, theo dõi tồn kho và hỗ trợ quản lý lô hàng theo hạn sử dụng.

---

# 2. Technology Stack

## Backend Framework

* Java 21
* Spring Boot 4

## Data Access

* Spring Data JPA
* Hibernate ORM
* MySQL

## Security

* Spring Security
* JWT Authentication

## Validation

* Jakarta Bean Validation

## Object Mapping

* MapStruct

## Utility

* Lombok

---

# 3. Architectural Style

Hệ thống áp dụng kiến trúc phân tầng (Layered Architecture).

Request Flow:

Client
↓
Controller
↓
Service
↓
Repository
↓
Database

Mỗi tầng chỉ được phép giao tiếp với tầng bên dưới.

---

# 4. Layer Responsibilities

## Controller Layer

Package:

controller

Nhiệm vụ:

* Tiếp nhận HTTP Request
* Validate dữ liệu đầu vào
* Chuyển request đến Service
* Trả HTTP Response

Không chứa:

* Business Logic
* Database Query
* Transaction Logic

Ví dụ:

* ProductController
* SupplierController
* ImportReceiptController
* ExportReceiptController

---

## Service Layer

Package:

service

Nhiệm vụ:

* Xử lý nghiệp vụ
* Điều phối nhiều repository
* Kiểm tra điều kiện nghiệp vụ
* Quản lý transaction

Ví dụ:

* Kiểm tra tồn kho trước khi xuất hàng
* Tạo batch khi nhập hàng
* Tính tổng tiền phiếu nhập
* Tính tổng tiền phiếu xuất

---

## Repository Layer

Package:

repository

Nhiệm vụ:

* Truy cập cơ sở dữ liệu
* Thực hiện CRUD
* Truy vấn dữ liệu bằng JPA

Không chứa:

* Business Logic
* Validation Logic

---

## Database Layer

MySQL được sử dụng làm hệ quản trị cơ sở dữ liệu chính.

Dữ liệu được tổ chức theo các nhóm:

* Product Management
* Supplier Management
* Customer Management
* User Management
* Inventory Management
* Import Management
* Export Management

---

# 5. Package Structure

Dự án hiện tại sử dụng Layer-Based Package Structure.

com.hung.warehouse_management_system

├── config
├── controller
├── dto
├── entity
├── enums
├── exception
├── mapper
├── repository
├── security
├── service
└── util

---

## config

Chứa các lớp cấu hình hệ thống.

Ví dụ:

* Security Configuration
* Bean Configuration
* CORS Configuration

---

## controller

Chứa các REST Controller.

Mỗi controller chịu trách nhiệm tiếp nhận request từ client và gọi service tương ứng.

---

## dto

Chứa các đối tượng truyền dữ liệu.

Bao gồm:

* Request DTO
* Response DTO

DTO được sử dụng để tách biệt API Model và Entity Model.

---

## entity

Chứa các JPA Entity ánh xạ tới database.

Ví dụ:

* Product
* Category
* Supplier
* Customer
* Batch
* ImportReceipt
* ExportReceipt

---

## enums

Chứa các kiểu enum được sử dụng trong hệ thống.

Ví dụ:

* UserRole
* ProductStatus
* CustomerType

---

## exception

Chứa các Custom Exception và Global Exception Handler.

Mục tiêu:

* Chuẩn hóa response lỗi
* Tách biệt xử lý lỗi khỏi business logic

---

## mapper

Chứa các MapStruct Mapper.

Nhiệm vụ:

* Entity → DTO
* DTO → Entity

---

## repository

Chứa các Spring Data JPA Repository.

Ví dụ:

* ProductRepository
* BatchRepository
* SupplierRepository

---

## security

Chứa các thành phần liên quan đến xác thực và phân quyền.

Ví dụ:

* JwtAuthenticationFilter
* JwtService
* SecurityConfig
* CustomUserDetailsService

---

## service

Chứa toàn bộ business logic của hệ thống.

Đây là tầng quan trọng nhất trong ứng dụng.

---

## util

Chứa các lớp tiện ích dùng chung.

Ví dụ:

* Date Utilities
* String Utilities

---

# 6. Security Architecture

Hệ thống sử dụng JWT Authentication.

Authentication Flow:

User Login
↓
Spring Security Authentication
↓
Generate JWT
↓
Return Access Token

Request Processing:

Request
↓
JWT Filter
↓
Validate Token
↓
Set Security Context
↓
Controller

Nguyên tắc:

* Mọi API được bảo vệ bởi Spring Security
* Chỉ người dùng đã xác thực mới được truy cập tài nguyên được cấp quyền

---

# 7. DTO Mapping Strategy

MapStruct được sử dụng để chuyển đổi dữ liệu giữa Entity và DTO.

Nguyên tắc:

Controller
↕
DTO

Service
↕
Entity

Repository
↕
Entity

Không trả Entity trực tiếp cho client.

Lợi ích:

* Giảm coupling
* Kiểm soát dữ liệu trả về
* Tăng tính bảo mật

---

# 8. Transaction Management

Các nghiệp vụ thay đổi dữ liệu phải được thực hiện trong transaction.

Ví dụ:

Tạo phiếu nhập:

1. Tạo ImportReceipt
2. Tạo ImportDetail
3. Tạo Batch (số lượng lô = số lượng dòng nhập)
4. Tồn kho tăng theo Batch mới (không cập nhật cột nào trên Product)

Nếu bất kỳ bước nào thất bại:

→ Rollback toàn bộ transaction.

---

# 9. Inventory Architecture

Tồn kho được lưu duy nhất ở Batch (`batches.remaining_quantity`). Product không lưu số lượng tồn (chuẩn 3NF).

Batch chứa:

* Mã lô hàng
* Ngày nhập
* Ngày hết hạn
* Số lượng còn lại

Mục đích:

* Theo dõi tồn kho
* Kiểm soát hạn sử dụng
* Hỗ trợ xuất kho FEFO (hết hạn sớm xuất trước)

Tính tồn kho của sản phẩm:

* `ProductServiceImpl` gọi `BatchRepository.sumAvailableByProductIds(...)` (một truy vấn `GROUP BY` cho cả trang) rồi gán vào `ProductResponse.stockQuantity`.
* Chỉ tính lô còn hàng và chưa hết hạn.
* Xuất kho dùng `BatchRepository.findExportableForUpdate(...)`: lọc lô hết hạn, sắp xếp FEFO, khóa `PESSIMISTIC_WRITE` để tránh trừ vượt khi xuất đồng thời.

Chi tiết schema và quy ước: xem `database-schema.md` (mục Normalization & Inventory Design) và `business-rule.md` (mục Inventory Rules).

---

# 9a. Pagination Rules

Danh sách có thể lớn phải phân trang phía server, không trả toàn bộ rồi lọc ở client.

* Endpoint danh sách phân trang: `GET /api/<resource>?page=0&size=12&keyword=...`
  * `page` bắt đầu từ 0, `size` mặc định 12, tối đa 100.
  * Có thể thêm bộ lọc theo từng resource (ví dụ sản phẩm: `keyword` theo tên sản phẩm/danh mục, `status`).
  * Sắp xếp mặc định cố định ở controller (sản phẩm: theo `name`, rồi `productId`).
* Response dùng `PageResponse<T>` (`dto/common`), không trả `PageImpl` của Spring:

```json
{
  "content": [],
  "page": 0,
  "size": 12,
  "totalElements": 0,
  "totalPages": 0,
  "first": true,
  "last": true
}
```

* Endpoint không phân trang `GET /api/<resource>/all` chỉ dành cho dropdown và dashboard cần toàn bộ dữ liệu. Không dùng cho bảng hiển thị.
* Trạng thái hiện tại: áp dụng cho **Product** (`GET /api/products` phân trang, `GET /api/products/all` không phân trang). Các resource khác sẽ áp dụng cùng quy ước khi cần.
* Frontend: `useProductsPage` (phân trang, `keepPreviousData`) cho bảng sản phẩm; `useProducts` (toàn bộ) cho dropdown và dashboard. Tìm kiếm debounce 300ms và reset về trang 0 khi đổi từ khóa.

---

# 10. Error Handling

Hệ thống sử dụng Global Exception Handler.

Các loại lỗi phổ biến:

* ResourceNotFoundException
* ValidationException
* BusinessException
* AuthenticationException
* AccessDeniedException

Response Format:

{
"success": false,
"message": "Product not found"
}

---

# 11. Design Principles

## Single Responsibility Principle

Mỗi class chỉ có một trách nhiệm chính.

---

## Dependency Injection

Sử dụng Constructor Injection.

Không sử dụng Field Injection.

---

## Separation of Concerns

Controller:

* HTTP Layer

Service:

* Business Logic

Repository:

* Data Access

---

## DTO First

Không expose Entity trực tiếp cho client.

---

## Thin Controller

Controller chỉ xử lý request và response.

Business Logic phải nằm trong Service.

---

# 12. Layer Dependency Rules

Được phép:

Controller
→ Service

Service
→ Repository

Repository
→ Database

Không được phép:

Controller → Repository

Repository → Service

Entity → Repository

Entity → Service

Mapper → Repository

---

# 13. Future Improvements

Các hướng mở rộng trong tương lai:

* Refresh Token
* Audit Logging
* Swagger/OpenAPI
* Dashboard thống kê
* Báo cáo doanh thu
* Quản lý nhiều kho
* Quản lý barcode
* Tích hợp AWS S3 cho hình ảnh sản phẩm
* Caching bằng Redis
