# Database Schema

## Overview

Hệ thống quản lý nhập xuất trái cây cho phép:

* Quản lý sản phẩm và danh mục.
* Quản lý nhà cung cấp.
* Quản lý khách hàng.
* Quản lý nhân viên và tài khoản hệ thống.
* Quản lý phiếu nhập.
* Quản lý phiếu xuất.
* Theo dõi lô hàng (Batch) phục vụ FIFO và quản lý hạn sử dụng.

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

Lưu thông tin trái cây.

| Field          | Type     |
| -------------- | -------- |
| product_id     | BIGINT   |
| category_id    | BIGINT   |
| name           | VARCHAR  |
| unit           | ENUM     |
| stock_quantity | DECIMAL  |
| status         | ENUM     |
| created_at     | DATETIME |
| updated_at     | DATETIME |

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

Lô hàng nhập kho.

| Field            | Type    |
| ---------------- | ------- |
| id               | BIGINT  |
| import_detail_id | BIGINT  |
| product_id       | BIGINT  |
| batch_number     | VARCHAR |
| import_date      | DATE    |
| expiry_date      | DATE    |
| quantity         | DECIMAL |

Relationship:

* Belongs to one ImportDetail.
* Belongs to one Product.

Purpose:

* FIFO inventory management.
* Expiration tracking.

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
