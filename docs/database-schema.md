# Database Schema

## Overview

Hệ thống quản lý kho hàng cho phép:

* Quản lý sản phẩm và danh mục.
* Quản lý nhà cung cấp.
* Quản lý khách hàng.
* Quản lý nhân viên và tài khoản hệ thống.
* Quản lý phiếu nhập.
* Quản lý phiếu xuất.
* Theo dõi lô hàng (Batch) phục vụ FEFO (xuất lô hết hạn sớm nhất trước) và quản lý hạn sử dụng.
* Tồn kho được lưu duy nhất ở Batch; số lượng của Product luôn được tính từ Batch (3NF).

---

# Entity Relationship

## Category

Lưu danh mục sản phẩm.

| Field       | Type     |
| ----------- | -------- |
| category_id | BIGINT   |
| name        | VARCHAR  |
| created_at  | DATETIME |

Relationship:

* One Category has many Products.

---

## Product

Lưu thông tin sản phẩm.

| Field          | Type     |
| -------------- | -------- |
| product_id     | BIGINT   |
| category_id    | BIGINT   |
| name           | VARCHAR  |
| unit           | ENUM     |
| status         | ENUM     |
| created_at     | DATETIME |
| updated_at     | DATETIME |

> **Không có cột tồn kho.** `Product` là master data. Số lượng tồn của sản phẩm là dữ liệu suy diễn nên **không được lưu** ở đây (tránh vi phạm 3NF và lệch số liệu). Tồn kho khả dụng được tính bằng:
>
> `stock(product) = SUM(batches.remaining_quantity) WHERE remaining_quantity > 0 AND expiry_date >= CURRENT_DATE`
>
> API trả về giá trị này ở trường `stockQuantity` của `ProductResponse` (chỉ đọc, lô đã hết hạn không được tính).

Relationship:

* Belongs to one Category.
* Appears in many ImportDetails.
* Appears in many ExportDetails.
* Has many Batches.

---

## Supplier

Lưu thông tin nhà cung cấp.

| Field         | Type    |
| ------------- | ------- |
| supplier_id   | BIGINT  |
| supplier_name | VARCHAR |
| email         | VARCHAR |
| phone         | VARCHAR |
| address       | VARCHAR |
| status        | ENUM    |

Relationship:

* One Supplier has many ImportReceipts.

---

## Customer

Lưu thông tin khách hàng.

| Field          | Type     |
| -------------- | -------- |
| customer_id    | BIGINT   |
| business_name  | VARCHAR  |
| contact_person | VARCHAR  |
| email          | VARCHAR  |
| phone          | VARCHAR  |
| address        | VARCHAR  |
| customer_type  | ENUM     |
| status         | ENUM     |
| created_at     | DATETIME |

Relationship:

* One Customer has many ExportReceipts.

---

## User

Tài khoản đăng nhập hệ thống.

| Field         | Type     |
| ------------- | -------- |
| user_id       | BIGINT   |
| username      | VARCHAR  |
| email         | VARCHAR  |
| password_hash | VARCHAR  |
| role          | ENUM     |
| status        | ENUM     |
| created_at    | DATETIME |

Relationship:

* One User belongs to one Employee.

---

## Employee

Thông tin nhân viên.

| Field       | Type    |
| ----------- | ------- |
| employee_id | BIGINT  |
| user_id     | BIGINT  |
| fullname    | VARCHAR |
| phone       | VARCHAR |
| address     | VARCHAR |
| birthdate   | DATE    |
| gender      | ENUM    |

Relationship:

* One Employee creates many ImportReceipts.
* One Employee creates many ExportReceipts.

---

## ImportReceipt

Phiếu nhập hàng.

| Field        | Type     |
| ------------ | -------- |
| import_id    | BIGINT   |
| supplier_id  | BIGINT   |
| employee_id  | BIGINT   |
| created_at   | DATETIME |
| total_amount | DECIMAL  |

Relationship:

* Belongs to one Supplier.
* Created by one Employee.
* Has many ImportDetails.

---

## ImportDetail

Chi tiết sản phẩm nhập.

| Field       | Type    |
| ----------- | ------- |
| id          | BIGINT  |
| import_id   | BIGINT  |
| product_id  | BIGINT  |
| quantity    | DECIMAL |
| unit_price  | DECIMAL |
| subtotal    | DECIMAL |
| expiry_date | DATE    |

Relationship:

* Belongs to one ImportReceipt.
* References one Product.
* Generates one or more Batches.

---

## Batch

Lô hàng nhập kho. **Đây là nơi lưu số lượng tồn kho duy nhất (Single Source of Truth).**

| Field              | Type    | Ghi chú |
| ------------------ | ------- | ------- |
| id                 | BIGINT  | |
| import_detail_id   | BIGINT  | |
| product_id         | BIGINT  | |
| batch_number       | VARCHAR | Duy nhất |
| import_date        | DATETIME | |
| expiry_date        | DATE    | |
| remaining_quantity | DECIMAL | Số lượng còn lại của lô, giảm dần khi xuất kho, không âm |

Relationship:

* Belongs to one ImportDetail.
* Belongs to one Product.
* Has many ExportBatchDetails (vết xuất kho theo lô).

Purpose:

* Quản lý tồn kho theo lô (nguồn dữ liệu để tính tồn của Product).
* FEFO inventory management (xuất lô có `expiry_date` sớm nhất trước).
* Expiration tracking.

Index:

* `ix_batches_fifo (product_id, expiry_date)` phục vụ truy vấn chọn lô khi xuất và truy vấn tổng tồn theo sản phẩm.

---

## ExportReceipt

Phiếu xuất hàng.

| Field        | Type     |
| ------------ | -------- |
| export_id    | BIGINT   |
| customer_id  | BIGINT   |
| employee_id  | BIGINT   |
| created_at   | DATETIME |
| total_amount | DECIMAL  |

Relationship:

* Belongs to one Customer.
* Created by one Employee.
* Has many ExportDetails.

---

## ExportDetail

Chi tiết sản phẩm xuất.

| Field      | Type    |
| ---------- | ------- |
| id         | BIGINT  |
| export_id  | BIGINT  |
| product_id | BIGINT  |
| quantity   | DECIMAL |
| unit_price | DECIMAL |
| subtotal   | DECIMAL |

Relationship:

* Belongs to one ExportReceipt.
* References one Product.


---

## ExportBatchDetail

Vết xuất kho theo lô: mỗi dòng xuất (ExportDetail) có thể lấy hàng từ nhiều lô.

| Field            | Type    |
| ---------------- | ------- |
| id               | BIGINT  |
| export_detail_id | BIGINT  |
| batch_id         | BIGINT  |
| quantity         | DECIMAL |

Relationship:

* Belongs to one ExportDetail.
* Belongs to one Batch.

Purpose:

* Truy vết hàng đã xuất lấy từ lô nào.
* Là cơ sở để hoàn kho đúng lô khi hủy phiếu xuất (tính năng tương lai).

---

# Normalization & Inventory Design (3NF)

Quy ước thiết kế chung cho toàn hệ thống. Mọi thay đổi schema phải tuân thủ các nguyên tắc dưới đây.

## 1. Nguyên tắc

* **Không lưu dữ liệu suy diễn (derived data) trên bảng master.** Nếu một giá trị tính được từ bảng khác thì tính khi truy vấn, không lưu cột riêng.
* **Single Source of Truth cho tồn kho:** `batches.remaining_quantity`.
* `products` chỉ lưu thông tin định danh và cấu hình sản phẩm (tên, đơn vị, danh mục, trạng thái).

## 2. Luồng dữ liệu tồn kho

```text
ImportDetail ──(tạo)──▶ Batch.remaining_quantity = quantity
Export ──(FEFO, trừ)──▶ Batch.remaining_quantity -= deducted  (+ ghi ExportBatchDetail)

Product.stockQuantity (API)  =  SUM(Batch.remaining_quantity)
                                 WHERE remaining_quantity > 0 AND expiry_date >= CURRENT_DATE
```

## 3. Ngoại lệ phi chuẩn hóa có chủ đích

`import_details.subtotal`, `export_details.subtotal`, `import_receipts.total_amount`, `export_receipts.total_amount` được lưu cứng để chốt giá trị tài chính tại thời điểm lập chứng từ (giá, số lượng không đổi sau khi phát hành). Đây là chứng từ kế toán nên được phép khác với dữ liệu suy diễn tồn kho.

## 4. Lịch sử migration liên quan

| Version | Nội dung |
| ------- | -------- |
| V1 | Baseline schema |
| V2 | Seed tài khoản admin |
| V3 | Seed danh mục, nhà cung cấp, khách hàng, sản phẩm |
| V4 | Bỏ cột `products.stock_quantity`. Tồn đầu kỳ có sẵn ở cột này được chuyển thành phiếu nhập "tồn đầu kỳ" + lô `OPEN-<product_id>` (đơn giá 0, hạn dùng placeholder = ngày chạy migration + 365 ngày) trước khi xóa cột. Sản phẩm đã có lô thì không bị tạo thêm. |

## 5. Hướng mở rộng (khi cần kiểm kê, hủy phiếu, thẻ kho)

Bổ sung bảng sổ cái bất biến `stock_movements` (product_id, batch_id, movement_type, quantity_delta, reference_type, reference_id, created_at, created_by). Khi đó `batches.remaining_quantity` trở thành số dư được cập nhật cùng transaction với việc ghi sổ cái. Không đưa số lượng trở lại bảng `products`.
