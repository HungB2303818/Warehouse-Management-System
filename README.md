# Warehouse Management System — Backend API

RESTful API quản lý kho hàng được xây dựng bằng **Java 21** và **Spring Boot 4**, hỗ trợ số hóa quy trình nhập/xuất kho, quản lý đối tác và theo dõi tồn kho theo lô hàng (Batch) và hạn sử dụng.

- **Frontend Repository:** [warehouse-frontend](https://github.com/HungB2303818/warehouse-frontend.git)
- **Backend Repository:** [Warehouse-Management-System](https://github.com/HungB2303818/Warehouse-Management-System.git)

---

## 1. Tổng quan chức năng hệ thống

| Phân hệ | Endpoint chính | Mô tả chức năng |
| :--- | :--- | :--- |
| **Xác thực & JWT** | `/api/auth/**` | Đăng ký tài khoản (`/register`), đăng nhập và cấp JWT token (`/authenticate`). |
| **Người dùng** | `/api/users` | Quản lý tài khoản người dùng, xem thông tin tài khoản hiện tại (`/me`). |
| **Nhân viên** | `/api/employees` | Thêm, sửa, xóa và tra cứu danh sách nhân viên. |
| **Danh mục** | `/api/categories` | Quản lý danh mục sản phẩm. |
| **Sản phẩm** | `/api/products` | Quản lý thông tin sản phẩm, đơn vị tính và trạng thái. Danh sách phân trang phía server (`page`, `size`, `keyword`, `status`); `/api/products/all` trả toàn bộ cho dropdown. Tồn kho (`stockQuantity`) được tính từ các lô, không lưu trên sản phẩm. |
| **Nhà cung cấp** | `/api/suppliers` | Quản lý thông tin và trạng thái nhà cung cấp. |
| **Khách hàng** | `/api/customers` | Quản lý khách hàng và tra cứu theo người liên hệ (`/contact-person`). |
| **Nhập kho** | `/api/imports` | Tạo và tra cứu phiếu nhập kho; tự động tạo mới các lô hàng (`Batch`) kèm hạn sử dụng và số lượng tồn. |
| **Lô hàng** | `/api/batches` | Tra cứu danh sách và chi tiết từng lô hàng trong kho. |
| **Xuất kho** | `/api/exports` | Tạo và tra cứu phiếu xuất kho; tự động trừ tồn kho các lô ưu tiên theo **hạn sử dụng tăng dần (FEFO)** và lưu vết chi tiết lô xuất. |
| **Giám sát** | `/actuator/health`, `/actuator/info` | Health check (`liveness`/`readiness`) phục vụ Docker và triển khai production. |

---

## 2. Công nghệ sử dụng

- **Ngôn ngữ & Framework:** Java 21, Spring Boot 4.0.5
- **Web & Bảo mật:** Spring Web, Spring Security (Stateless JWT via `jjwt 0.11.5`), Jakarta Bean Validation
- **Dữ liệu & Migration:** Spring Data JPA (Hibernate), MySQL 8, Flyway
- **Mapping & Tiện ích:** MapStruct 1.6.3, Lombok, Spring Boot Actuator
- **Đóng gói & Triển khai:** Docker, Docker Compose (multi-stage build với Maven & Temurin JRE 21)

---

## 3. Cấu trúc thư mục

```text
.
├── docs/                        # Tài liệu kiến trúc, business rules, schema & sơ đồ PlantUML
├── postman/                     # Environment & collection dùng cho Postman
├── scripts/                     # Script hỗ trợ kiểm thử nhanh trên local
├── src/
│   ├── main/
│   │   ├── java/com/hung/warehouse_management_system/
│   │   │   ├── config/          # Cấu hình Security, CORS, JWT properties, EnvironmentPostProcessor
│   │   │   ├── controller/      # REST Controllers
│   │   │   ├── dto/             # Request/Response DTOs theo từng module
│   │   │   ├── entity/          # JPA Entities
│   │   │   ├── enums/           # Enums trạng thái, vai trò, đơn vị
│   │   │   ├── exception/       # GlobalExceptionHandler & Custom Exceptions
│   │   │   ├── mapper/          # MapStruct mappers
│   │   │   ├── repository/      # Spring Data JPA Repositories
│   │   │   ├── security/        # JwtService, JwtAuthenticationFilter, UserDetailsServiceImpl
│   │   │   └── service/         # Business logic (Interface + Impl)
│   │   └── resources/
│   │       ├── db/migration/    # Flyway SQL migrations (V1 - V4)
│   │       ├── application.properties
│   │       ├── application-dev.properties
│   │       └── application-prod.properties
│   └── test/                    # Unit & Context tests
├── .env.example                 # Mẫu biến môi trường
├── docker-compose.yml           # Chạy trọn bộ App + MySQL 8 (prod profile)
├── Dockerfile                   # Multi-stage Docker build
└── pom.xml
```

---

## 4. Hướng dẫn cài đặt & chạy dự án

### Yêu cầu trước khi cài đặt
- **Cách 1 (Docker):** Docker & Docker Compose
- **Cách 2 (Local):** JDK 21, Maven 3.9+ (hoặc dùng `./mvnw` / `mvnw.cmd`), MySQL 8

---

### Cách 1: Chạy nhanh bằng Docker Compose (Khuyên dùng)

Docker Compose sẽ khởi tạo đồng thời container **MySQL 8** và container **Backend** với profile `prod`.

1. **Clone repository:**
   ```bash
   git clone https://github.com/HungB2303818/Warehouse-Management-System.git
   cd Warehouse-Management-System
   ```

2. **Tạo file `.env` từ mẫu:**
   ```bash
   cp .env.example .env
   ```

3. **Cập nhật các biến bắt buộc trong `.env`:**
   - `DB_PASSWORD`: mật khẩu MySQL
   - `JWT_SECRET`: chuỗi Base64 có độ dài tối thiểu **32 bytes** sau decode (ứng dụng sẽ từ chối khởi động nếu thiếu hoặc yếu). Tạo nhanh bằng lệnh:
     ```bash
     openssl rand -base64 48
     ```
   - `CORS_ALLOWED_ORIGINS`: origin của Frontend (ví dụ `http://localhost:5173,http://localhost:3000`)

4. **Build và khởi chạy:**
   ```bash
   docker compose --profile full up --build
   ```

5. **Kiểm tra trạng thái:**
   - API chạy mặc định tại `http://localhost:10000`
   - Health check: `GET http://localhost:10000/actuator/health`

---

### Cách 2: Chạy Backend Local kết nối Docker MySQL (Dev profile)

1. **Khởi động Docker MySQL:**
   ```bash
   cp .env.example .env   # điền DB_PASSWORD và JWT_SECRET nếu chưa có
   docker compose up -d
   ```
   - Docker MySQL lắng nghe tại `127.0.0.1:3307` (tránh xung đột cổng `3306` local) và tạo sẵn schema `warehouse`.
   - Thông tin kết nối mặc định được cấu hình trong [application-dev.properties](src/main/resources/application-dev.properties).

2. **Cài đặt dependencies & chạy ứng dụng:**
   ```bash
   mvn -q dependency:resolve
   mvn spring-boot:run
   ```
   - Ứng dụng mặc định dùng profile `dev` và lắng nghe tại `http://localhost:8080`.
   - Flyway sẽ tự động chạy migration trong `src/main/resources/db/migration` khi khởi động.

3. **Chạy test:**
   ```bash
   mvn test
   ```

---

## 5. Cấu hình biến môi trường chính

Xem chi tiết tại [.env.example](.env.example). Một số biến quan trọng khi triển khai:

| Biến | Mô tả | Mặc định / Lưu ý |
| :--- | :--- | :--- |
| `SPRING_PROFILES_ACTIVE` | Profile chạy ứng dụng (`dev` hoặc `prod`) | `dev` |
| `PORT` / `SERVER_PORT` | Cổng lắng nghe HTTP (`PORT` được ưu tiên ở `prod`) | `8080` (local) / `10000` (compose) |
| `DB_URL` | JDBC URL kết nối MySQL | Bắt buộc ở `prod` |
| `DB_USERNAME` / `DB_PASSWORD` | Tài khoản kết nối MySQL | Bắt buộc ở `prod` |
| `JWT_SECRET` | Khóa ký JWT (Base64 >= 32 bytes) | Bắt buộc ở `prod` |
| `JWT_EXPIRATION_MS` | Thời gian sống của JWT (ms) | `86400000` (24 giờ) |
| `CORS_ALLOWED_ORIGINS` | Danh sách origin frontend cho phép (cách nhau bằng dấu `,`, không có `/` cuối) | `http://localhost:5173,http://localhost:3000` |
| `FLYWAY_BASELINE_ON_MIGRATE` | Cho phép baseline nếu DB đã có bảng sẵn | `false` ở `prod` |

---

## 6. Tài liệu chi tiết

- Kiến trúc hệ thống: [docs/architecture.md](docs/architecture.md)
- Quy tắc nghiệp vụ: [docs/business-rule.md](docs/business-rule.md)
- Thiết kế cơ sở dữ liệu: [docs/database-schema.md](docs/database-schema.md)
- Sơ đồ tuần tự (PlantUML): [docs/diagrams/README.md](docs/diagrams/README.md)
