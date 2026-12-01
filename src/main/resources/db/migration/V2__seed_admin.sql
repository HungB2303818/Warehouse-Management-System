-- Seed initial administrator account and employee record

INSERT INTO users (username, email, password_hash, status, role, created_at)
SELECT 'admin', 'admin@warehouse.local', '$2a$10$JeW7YezexEvajcCPWq9LrOUwMJV4Sut2ODsNYNuDuzFPmvMcS0fju', 'ACTIVE', 'ADMIN', NOW(6)
WHERE NOT EXISTS (
    SELECT 1 FROM users WHERE username = 'admin'
);

INSERT INTO employees (user_id, fullname, address, phone, birthdate, gender)
SELECT u.user_id, 'System Administrator', 'Head Office', '0900000001', '1990-01-01', 'MALE'
FROM users u
WHERE u.username = 'admin'
  AND NOT EXISTS (
      SELECT 1 FROM employees e WHERE e.user_id = u.user_id
  );
