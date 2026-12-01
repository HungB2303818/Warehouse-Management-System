# Authentication Sequence Diagrams (Sơ đồ tuần tự Auth)

Tài liệu này mô tả chi tiết các sơ đồ tuần tự (Sequence Diagrams) cho phân hệ Xác thực & Phân quyền (**Authentication & Authorization**) trong Warehouse Management System bằng mã **PlantUML**.

---

## 1. Danh sách file sơ đồ PlantUML

| File | Mô tả | Endpoint / Class chính |
| :--- | :--- | :--- |
| [`auth-sequence.puml`](./auth-sequence.puml) | **File tổng hợp** chứa đầy đủ cả 3 luồng xác thực | Toàn bộ phân hệ Auth |
| [`auth-register-sequence.puml`](./auth-register-sequence.puml) | Luồng **Đăng ký tài khoản** | `POST /api/auth/register` |
| [`auth-login-sequence.puml`](./auth-login-sequence.puml) | Luồng **Đăng nhập & Xác thực** | `POST /api/auth/authenticate` |
| [`jwt-filter-sequence.puml`](./jwt-filter-sequence.puml) | Luồng **Kiểm tra JWT & Phân quyền** | `JwtAuthenticationFilter` |
| [`create-import-receipt-sequence.puml`](./create-import-receipt-sequence.puml) | Luồng **Tạo phiếu nhập kho & sinh Batch** | `POST /api/imports` |

---

## 2. Ánh xạ các thành phần (Participants) tới Codebase

| Tên trong Sơ đồ | Kiểu | Lớp Java tương ứng trong source code |
| :--- | :--- | :--- |
| `Client` | Actor | Frontend App, Postman hoặc Mobile Client |
| `AuthController` | Boundary | [`AuthController.java`](../../src/main/java/com/hung/warehouse_management_system/controller/AuthController.java) |
| `AuthServiceImpl` | Control | [`AuthServiceImpl.java`](../../src/main/java/com/hung/warehouse_management_system/service/impl/AuthServiceImpl.java) |
| `AuthenticationManager` | Control | Spring Security Core Bean cấu hình tại [`ApplicationConfig.java`](../../src/main/java/com/hung/warehouse_management_system/config/ApplicationConfig.java) |
| `DaoAuthenticationProvider` | Control | Spring Security Provider cấu hình tại [`ApplicationConfig.java`](../../src/main/java/com/hung/warehouse_management_system/config/ApplicationConfig.java) |
| `UserDetailsServiceImpl` | Control | [`UserDetailsServiceImpl.java`](../../src/main/java/com/hung/warehouse_management_system/security/user/UserDetailsServiceImpl.java) |
| `UserRepository` | Database | [`UserRepository.java`](../../src/main/java/com/hung/warehouse_management_system/repository/UserRepository.java) |
| `EmployeeRepository` | Database | [`EmployeeRepository.java`](../../src/main/java/com/hung/warehouse_management_system/repository/EmployeeRepository.java) |
| `PasswordEncoder` | Control | `BCryptPasswordEncoder` cấu hình tại [`ApplicationConfig.java`](../../src/main/java/com/hung/warehouse_management_system/config/ApplicationConfig.java) |
| `JwtService` | Control | [`JwtService.java`](../../src/main/java/com/hung/warehouse_management_system/security/jwt/JwtService.java) |
| `JwtAuthenticationFilter` | Control | [`JwtAuthenticationFilter.java`](../../src/main/java/com/hung/warehouse_management_system/security/jwt/JwtAuthenticationFilter.java) |
| `UserMapper` | Control | [`UserMapper.java`](../../src/main/java/com/hung/warehouse_management_system/mapper/UserMapper.java) |
| `GlobalExceptionHandler` | Boundary | [`GlobalExceptionHandler.java`](../../src/main/java/com/hung/warehouse_management_system/exception/GlobalExceptionHandler.java) |

---

## 3. Cách xem và render sơ đồ PlantUML

### Cách 1: Sử dụng Extension trong VS Code / Cursor
1. Cài đặt extension **PlantUML** (`jebbs.plantuml`).
2. Mở file `.puml` bất kỳ.
3. Nhấn tổ hợp phím `Alt + D` để xem bản xem trước (Preview) trực tiếp.
4. Nhấn chuột phải chọn `PlantUML: Export Current Diagram` để xuất thành file ảnh PNG/SVG.

### Cách 2: Sử dụng Plugin trong IntelliJ IDEA
1. Cài đặt plugin **PlantUML Integration**.
2. Mở file `.puml`, cửa sổ Preview sẽ tự động hiển thị bên phải màn hình.

### Cách 3: Sử dụng công cụ trực tuyến
1. Mở trang web [PlantText](https://www.planttext.com/) hoặc [PlantUML Online Server](https://www.plantuml.com/plantuml/uml/).
2. Copy toàn bộ nội dung trong file `.puml` và dán vào trình soạn thảo trực tuyến.
