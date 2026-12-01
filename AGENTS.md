# AGENTS.md

## Project
REST API một module (`com.hung.warehouse_management_system`). Java 21, Spring Boot 4, Maven, MySQL 8, Flyway, MapStruct, JWT.
Bối cảnh sản phẩm và hướng dẫn chạy nằm trong `README.md`. File này chỉ chứa quy ước cho agent.

## Commands
- Cài / tải dependency: `mvn -q dependency:resolve`
- Chạy local (`dev` profile): `mvn spring-boot:run`
- Test hết: `mvn test`
- Một class: `mvn test -Dtest=TenClassTest`
- Một method: `mvn test -Dtest=TenClassTest#tenMethod`
- Package, bỏ test: `mvn -q -DskipTests package`
- Dùng `mvn` đã cài trên máy. Không dùng Maven Wrapper.

## Map
- `src/main/java/com/hung/warehouse_management_system/controller/` HTTP, không chứa nghiệp vụ
- `src/main/java/com/hung/warehouse_management_system/service/` & `service/impl/` nghiệp vụ, không phụ thuộc web
- `src/main/java/com/hung/warehouse_management_system/repository/` truy cập MySQL
- `src/main/java/com/hung/warehouse_management_system/entity/` & `enums/` JPA entities và enums
- `src/main/java/com/hung/warehouse_management_system/dto/<domain>/` request và response DTO, không trả entity ra API
- `src/main/java/com/hung/warehouse_management_system/mapper/` MapStruct mappers (Entity <-> DTO)
- `src/main/java/com/hung/warehouse_management_system/exception/` `GlobalExceptionHandler` và custom exceptions
- `src/main/java/com/hung/warehouse_management_system/security/` JWT filter/service và `UserDetailsServiceImpl`
- `src/main/java/com/hung/warehouse_management_system/config/` cấu hình Spring (`SecurityConfig`, `ApplicationConfig`, `properties/`, `RequiredConfigEnvironmentPostProcessor`)
- `src/main/resources/application.properties` & `application-prod.properties` cấu hình dùng biến môi trường `${...}`, không chứa secret thật
- `src/main/resources/application-dev.properties` cấu hình local dev (đã loại khỏi Docker prod image qua `.dockerignore`)
- `src/main/resources/db/migration/` Flyway SQL migrations (`V<n>__<mota>.sql`)
- `src/test/java/` test cùng package với code được test
- `docs/` tài liệu kiến trúc, business rules, schema và PlantUML diagrams
- Không sửa `target/` hay file generate

## Stack rules
- Java 21. Không hạ syntax xuống bản cũ hơn.
- Jakarta, không javax: `jakarta.validation`, `jakarta.persistence`, `jakarta.servlet`.
- Dependency Spring Boot lấy version từ parent BOM. Không ghi version lẻ cho starter trừ khi BOM không quản lý.
- REST JSON. Lỗi đi qua `@RestControllerAdvice` (`GlobalExceptionHandler`), không trả status thô trong controller.
- Validation bằng Bean Validation trên request DTO; mapping qua MapStruct.
- Repository không bị controller gọi trực tiếp.

## Database
- MySQL 8. Kết nối local lấy từ `.env` (mẫu tại `.env.example`), `application-dev.properties`, hoặc `application-local.properties` (`.env` và `application-local.*` nằm trong `.gitignore`).
- `application.properties` và `application-prod.properties` chỉ dùng placeholder `${...}`, không chứa mật khẩu hay JWT secret thật.
- `spring.jpa.hibernate.ddl-auto=validate`: Flyway quản lý schema, Hibernate không tự tạo hoặc sửa bảng.
- Schema đổi bằng Flyway (`src/main/resources/db/migration/`), một file mới cho mỗi thay đổi, không sửa migration đã commit.
- Agent chỉ đề xuất file migration và diff. Không chạy migration, không áp schema lên database nào, kể cả local, trừ khi người dùng yêu cầu rõ trong phiên đó.

## Testing
- JUnit Jupiter qua `spring-boot-starter-test` (và các starter test theo slice trong `pom.xml`).
- Test đơn vị không cần nâng context, trừ khi đang test slice web hoặc data.
- Endpoint mới cần ít nhất một test cho đường thành công và một test cho lỗi validation hoặc not-found.
- Không xóa hoặc `@Disabled` test để cho xanh.
- Test mới không trỏ vào MySQL thật; dùng Mockito hoặc Testcontainers. (Lưu ý `WarehouseManagementSystemApplicationTests` là `@SpringBootTest` context load test hiện có).

## Done
- `mvn test` pass
- Không commit `.env`, `application-local.properties`, `.idea/`, credential, dump database
- Diff chỉ đúng phạm vi việc được giao
- Migration nếu có chỉ là file đề xuất, chưa được áp dụng

## Do not
- Không refactor ngoài việc được giao
- Không nâng version Spring Boot, Java, hay plugin trong lúc làm feature
- Không thêm ORM hoặc thư viện mới khi starter hiện có đã đủ
- Không log mật khẩu, token, hay chuỗi kết nối đầy đủ
