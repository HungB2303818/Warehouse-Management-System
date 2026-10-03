# AGENTS.md

## Project
REST API một module. Java 21, Spring Boot 4, Maven, MySQL.
Bối cảnh sản phẩm nằm trong README.md. File này chỉ chứa quy ước cho agent.

## Commands
- Cài / tải dependency: `mvn -q dependency:resolve`
- Chạy: `mvn spring-boot:run`
- Test hết: `mvn test`
- Một class: `mvn test -Dtest=TenClassTest`
- Một method: `mvn test -Dtest=TenClassTest#tenMethod`
- Package, bỏ test: `mvn -q -DskipTests package`
- Dùng `mvn` đã cài trên máy. Không dùng Maven Wrapper.

## Map
- `src/main/java/.../controller` HTTP, không chứa nghiệp vụ
- `src/main/java/.../service` nghiệp vụ, không phụ thuộc web
- `src/main/java/.../repository` truy cập MySQL
- `src/main/java/.../dto` request và response, không trả entity ra API
- `src/main/resources/application.yml` cấu hình. Secret không nằm trong file này
- `src/test/java` test cùng package với code được test
- Không sửa `target/` hay file generate

## Stack rules
- Java 21. Không hạ syntax xuống bản cũ hơn.
- Jakarta, không javax: `jakarta.validation`, `jakarta.persistence`, `jakarta.servlet`.
- Dependency Spring Boot lấy version từ parent BOM. Không ghi version lẻ cho starter trừ khi BOM không quản lý.
- REST JSON. Lỗi đi qua một `@ControllerAdvice`, không trả status thô trong controller.
- Validation bằng Bean Validation trên request DTO.
- Repository không bị controller gọi trực tiếp.

## Database
- MySQL. Kết nối local lấy từ biến môi trường hoặc `application-local.yml` (file này nằm trong `.gitignore`).
- Có `.env.example` hoặc `application.yml` với placeholder, không có mật khẩu thật.
- Schema đổi bằng migration (Flyway hoặc Liquibase), một file mới cho mỗi thay đổi, không sửa migration đã commit.
- Agent chỉ đề xuất file migration và diff. Không chạy migration, không áp schema lên database nào, kể cả local, trừ khi người dùng yêu cầu rõ trong phiên đó.

## Testing
- JUnit Jupiter qua `spring-boot-starter-test`.
- Test đơn vị không cần nâng context, trừ khi đang test slice web hoặc data.
- Endpoint mới cần ít nhất một test cho đường thành công và một test cho lỗi validation hoặc not-found.
- Không xóa hoặc `@Disabled` test để cho xanh.
- Không trỏ test vào MySQL thật. Dùng Testcontainers hoặc database test đã khai báo sẵn trong project.

## Done
- `mvn test` pass
- Không commit `.env`, `application-local.yml`, credential, dump database
- Diff chỉ đúng phạm vi việc được giao
- Migration nếu có chỉ là file đề xuất, chưa được áp dụng

## Do not
- Không refactor ngoài việc được giao
- Không nâng version Spring Boot, Java, hay plugin trong lúc làm feature
- Không thêm ORM hoặc thư viện mới khi starter hiện có đã đủ
- Không log mật khẩu, token, hay chuỗi kết nối đầy đủ
