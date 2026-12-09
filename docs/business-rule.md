# Business Rules

## 1. Purpose

Tài liệu này mô tả các quy tắc nghiệp vụ của hệ thống Warehouse Management System.

Mọi xử lý trong Service Layer phải tuân thủ các quy tắc được định nghĩa tại đây.

---

# 2. Product Management

## BR-PRODUCT-001

Tên sản phẩm không được để trống.

---

## BR-PRODUCT-002

Tên sản phẩm phải là duy nhất trong hệ thống.

Không được tạo hai sản phẩm có cùng tên.

---

## BR-PRODUCT-003

Mỗi sản phẩm phải thuộc đúng một danh mục.

---

## BR-PRODUCT-004

Sản phẩm ngừng kinh doanh (INACTIVE) không được xuất hiện trong phiếu nhập hoặc phiếu xuất mới.

---

## BR-PRODUCT-005

Sản phẩm không lưu số lượng tồn. Tồn kho của sản phẩm được tính từ Batch (xem BR-INVENTORY-005, BR-INVENTORY-006).

---

## BR-PRODUCT-006

Danh sách sản phẩm cho bảng/lưới hiển thị phải được phân trang phía server (xem mục Pagination Rules trong architecture.md).

---

# 3. Category Management

## BR-CATEGORY-001

Tên danh mục phải là duy nhất.

---

## BR-CATEGORY-002

Không được xóa danh mục đang được sử dụng bởi sản phẩm.

---

# 4. Supplier Management

## BR-SUPPLIER-001

Nhà cung cấp phải có:

* Tên
* Số điện thoại

---

## BR-SUPPLIER-002

Nhà cung cấp bị vô hiệu hóa (INACTIVE) không được sử dụng để tạo phiếu nhập mới.

---

# 5. Customer Management

## BR-CUSTOMER-001

Khách hàng phải có:

* Tên doanh nghiệp
* Số điện thoại

---

## BR-CUSTOMER-002

Khách hàng bị vô hiệu hóa không được tạo phiếu xuất mới.

---

# 6. User Management

## BR-USER-001

Username là duy nhất.

---

## BR-USER-002

Email là duy nhất.

---

## BR-USER-003

Mỗi User chỉ được liên kết với một Employee.

---

## BR-USER-004

User bị khóa không được đăng nhập.

---

# 7. Import Rules

## BR-IMPORT-001

Phiếu nhập phải có ít nhất một dòng chi tiết.

---

## BR-IMPORT-002

Mỗi dòng nhập phải có:

* Product
* Quantity
* Unit Price

---

## BR-IMPORT-003

Quantity phải lớn hơn 0.

---

## BR-IMPORT-004

Unit Price phải lớn hơn 0.

---

## BR-IMPORT-005

Subtotal được tính:

subtotal = quantity × unit_price

---

## BR-IMPORT-006

Total Amount được tính:

total_amount = SUM(all subtotals)

---

## BR-IMPORT-007

Khi tạo phiếu nhập thành công:

Hệ thống phải:

1. Tạo ImportReceipt
2. Tạo ImportDetails
3. Tạo Batch tương ứng (mỗi dòng nhập một lô)
4. Tồn kho tăng tương ứng do Batch mới (không có bước cập nhật riêng trên Product)

Tất cả phải nằm trong cùng transaction.

---

## BR-IMPORT-008

Mỗi dòng nhập tạo ra một Batch mới.

---

## BR-IMPORT-009

Batch phải có:

* Batch Number
* Import Date
* Expiry Date
* Quantity

---

## BR-IMPORT-010

Expiry Date phải lớn hơn Import Date.

---

# 8. Inventory Rules

## BR-INVENTORY-001

Tồn kho không được âm.

---

## BR-INVENTORY-002

Sau khi nhập hàng, số lượng của lô mới (`batch.remaining_quantity`) bằng số lượng dòng nhập:

batch.remaining_quantity = import_detail.quantity

---

## BR-INVENTORY-003

Sau khi xuất hàng, số lượng của các lô được chọn bị trừ:

batch.remaining_quantity = batch.remaining_quantity - deducted_quantity

---

## BR-INVENTORY-004

Không được xuất vượt quá tồn kho khả dụng hiện tại (tổng lô còn hàng và chưa hết hạn).

---

## BR-INVENTORY-005

Tồn kho chỉ được lưu ở Batch (`batches.remaining_quantity`). Bảng `products` không được có cột số lượng tồn.

---

## BR-INVENTORY-006

Tồn kho của một sản phẩm là dữ liệu suy diễn, luôn được tính từ Batch:

stock(product) = SUM(batch.remaining_quantity)
với batch.product = product, batch.remaining_quantity > 0 và batch.expiry_date >= ngày hiện tại

Lô đã hết hạn không được tính vào tồn kho khả dụng.

---

## BR-INVENTORY-007

API trả danh sách sản phẩm phải tính tồn kho của cả trang bằng một truy vấn tổng hợp (không truy vấn riêng từng sản phẩm). Client không được ghi trực tiếp số lượng tồn của sản phẩm (không có trường tồn kho trong request tạo/sửa sản phẩm).

---

# 9. Export Rules

## BR-EXPORT-001

Phiếu xuất phải có ít nhất một dòng chi tiết.

---

## BR-EXPORT-002

Mỗi dòng xuất phải có:

* Product
* Quantity
* Unit Price

---

## BR-EXPORT-003

Quantity phải lớn hơn 0.

---

## BR-EXPORT-004

Unit Price phải lớn hơn 0.

---

## BR-EXPORT-005

Hệ thống phải kiểm tra tồn kho trước khi xuất.

Nếu tồn kho không đủ:

→ Từ chối giao dịch.

---

## BR-EXPORT-006

Subtotal được tính:

subtotal = quantity × unit_price

---

## BR-EXPORT-007

Total Amount được tính:

total_amount = SUM(all subtotals)

---

## BR-EXPORT-008

Xuất kho phải tuân thủ nguyên tắc FEFO.

FEFO (First Expired First Out):

Lô có hạn sử dụng (`expiry_date`) sớm hơn được xuất trước. Nếu cùng hạn sử dụng thì lô nhập sớm hơn (`import_date`), rồi `id` nhỏ hơn, được xuất trước.

Ví dụ:

Batch A:

* Quantity: 100
* Expiry Date: 01/03

Batch B:

* Quantity: 100
* Expiry Date: 10/03

Xuất 120:

Kết quả:

* Batch A xuất 100
* Batch B xuất 20

---

## BR-EXPORT-009

Không được xuất từ Batch đã hết hạn (`expiry_date` nhỏ hơn ngày hiện tại). Các lô này bị loại khỏi truy vấn chọn lô khi xuất.

---

## BR-EXPORT-010

Sau khi xuất thành công:

1. Tạo ExportReceipt
2. Tạo ExportDetails
3. Trừ số lượng Batch (`remaining_quantity`)
4. Ghi vết ExportBatchDetail

Tất cả phải nằm trong cùng transaction. Các Batch được chọn phải bị khóa ghi (`PESSIMISTIC_WRITE`) để hai phiếu xuất đồng thời không trừ vượt số lượng lô.

---

# 10. Batch Rules

## BR-BATCH-001

Batch Number phải là duy nhất.

---

## BR-BATCH-002

Batch Quantity không được âm.

---

## BR-BATCH-003

Batch có quantity = 0 được xem là đã sử dụng hết.

---

## BR-BATCH-004

Batch hết hạn không được sử dụng cho giao dịch xuất mới.

---

## BR-BATCH-005

Batch được sắp xếp theo Expiry Date (rồi Import Date) khi thực hiện FEFO.

---

# 11. Security Rules

## BR-SECURITY-001

Mọi request ngoài API đăng nhập phải được xác thực.

---

## BR-SECURITY-002

JWT Token phải hợp lệ.

---

## BR-SECURITY-003

Người dùng không có quyền phù hợp không được thực hiện thao tác bị hạn chế.

---

# 12. Error Handling Rules

## BR-ERROR-001

Mọi lỗi nghiệp vụ phải trả về thông báo rõ ràng.

Ví dụ:

* Product not found
* Insufficient stock
* Batch expired

---

## BR-ERROR-002

Không trả stack trace cho client.

---

# 13. Transaction Rules

## BR-TRANSACTION-001

Các nghiệp vụ sau phải chạy trong transaction:

* Create Import Receipt
* Create Export Receipt (bao gồm trừ Batch)
* Adjust Batch quantity

---

## BR-TRANSACTION-002

Nếu bất kỳ bước nào thất bại:

→ Rollback toàn bộ transaction.
