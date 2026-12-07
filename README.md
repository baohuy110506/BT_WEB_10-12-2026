# BT_WEB_10-12-2026 - Spring Boot RESTful API, GraphQL, AJAX & Thymeleaf

Ứng dụng Spring Boot minh họa:
1. **RESTful API + AJAX** cho CRUD, tìm kiếm và phân trang trên bảng `Category` và `Product` (hỗ trợ upload file ảnh).
2. **GraphQL API + AJAX** trên **Thymeleaf**:
   - Hiển thị tất cả `Product` sắp xếp theo giá (`unitPrice`) từ thấp đến cao trên trang Home.
   - Lấy tất cả `Product` của 01 `Category` hiển thị trên trang Home.
   - CRUD, tìm kiếm có phân trang trên bảng `Category` và `Product`.

## Công nghệ sử dụng
- Spring Boot 3.4.3 (Java 21)
- Spring Web, Spring Data JPA, Spring for GraphQL, Thymeleaf + Layout Dialect
- H2 In-Memory Database (chạy trực tiếp không cần cấu hình DB ngoài)
- Bootstrap 5, FontAwesome 6, jQuery AJAX

## Cách chạy ứng dụng
```bash
mvn spring-boot:run
```
Hoặc chạy class `vn.iotstar.BtWebApplication` trong IDE.

## Các đường dẫn chính
- Trang chủ (GraphQL AJAX): `http://localhost:8080/`
- Quản lý Category (CRUD + Tìm kiếm + Phân trang): `http://localhost:8080/admin/categories`
- Quản lý Product (CRUD + Tìm kiếm + Phân trang): `http://localhost:8080/admin/products`
- GraphiQL Explorer: `http://localhost:8080/graphiql`
- GraphQL Endpoint: `POST http://localhost:8080/graphql`
- H2 Console: `http://localhost:8080/h2-console` (`jdbc:h2:mem:btwebdb`, user `sa`, password rỗng)
