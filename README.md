# ToDoList Backend

Backend cho ứng dụng Quản lý công việc (Todo List) được xây dựng bằng Spring Boot. Dự án cung cấp các API REST để tạo, sửa, xóa, tìm kiếm, lọc và sắp xếp công việc.

## 1. Công nghệ sử dụng

- Java 21
- Spring Boot 4.1.0
- Spring Web MVC
- Spring Data JPA + Hibernate
- PostgreSQL
- Lombok
- MapStruct
- Validation
- Springdoc OpenAPI (Swagger)

## 2. Luồng xử lý dữ liệu (Entity Flow)

Dự án đi theo luồng xử lý sau:

1. Client gửi request đến controller.
2. Controller nhận request và gọi service.
3. Service xử lý nghiệp vụ và tương tác với repository.
4. Repository thao tác với entity `ToDo` trong database.
5. Kết quả được map sang DTO response và trả về client.

Ví dụ với chức năng tạo công việc:

`POST /toDos` -> `ToDoController` -> `ToDoServiceImpl` -> `ToDoRepository` -> `ToDo` entity -> `ToDoMapper` -> `ToDoResponse`

## 3. Cấu trúc dự án

```text
src/main/java/iuh/fit/todolistbackend/
├── controller/           # REST controller
├── dto/
│   ├── request/         # DTO request
│   └── response/        # DTO response
├── entity/
│   ├── enums/           # Enum trạng thái, ưu tiên, sort
│   └── specification/   # Specification cho query động
├── exception/           # Xử lý exception
├── mapper/              # MapStruct mapper
├── repository/          # Spring Data Repository
├── service/
│   └── impl/            # Implement service
└── ToDoListBackendApplication.java
```

## 4. Entity chính

Entity chính là `ToDo` với các thuộc tính:

- `id`: UUID
- `title`: tiêu đề công việc, bắt buộc
- `description`: mô tả
- `status`: trạng thái (`TODO`, `IN_PROGRESS`, `DONE`)
- `priority`: độ ưu tiên (`LOW`, `MEDIUM`, `HIGH`)
- `dueDate`: hạn hoàn thành
- `position`: vị trí trong danh sách
- `createdAt`, `updatedAt`: thời gian tạo/cập nhật

## 5. Các endpoint API

Tất cả response đều được bọc theo cấu trúc:

```json
{
  "code": 1000,
  "message": "Success",
  "result": {}
}
```

### 5.1 Quản lý công việc

| Method | Endpoint           | Mô tả                                                |
| ------ | ------------------ | ---------------------------------------------------- |
| POST   | `/toDos`           | Tạo công việc mới                                    |
| PUT    | `/toDos/{id}`      | Cập nhật công việc                                   |
| DELETE | `/toDos/{id}`      | Xóa công việc                                        |
| GET    | `/toDos`           | Lấy danh sách công việc, có thể lọc/tìm kiếm/sắp xếp |
| PATCH  | `/toDos/reorder`   | Cập nhật lại vị trí các công việc                    |
| PATCH  | `/toDos/{id}/move` | Di chuyển công việc sang cột khác hoặc vị trí khác   |

### 5.2 Query parameters cho GET `/toDos`

- `search`: tìm kiếm theo tiêu đề hoặc mô tả
- `status`: lọc theo trạng thái (`TODO`, `IN_PROGRESS`, `DONE`)
- `sortBy`: sắp xếp theo `POSITION`, `TITLE`, `DUE_DATE`, `CREATED_AT`, `UPDATED_AT`, `PRIORITY`
- `direction`: `ASC` hoặc `DESC`

Ví dụ:

```bash
GET /toDos?search=meeting&status=TODO&sortBy=POSITION&direction=ASC
```

## 6. Cách chạy dự án

### Yêu cầu

- Java 21
- Maven
- PostgreSQL

### Bước 1: Cài đặt môi trường

Tạo database PostgreSQL và cấu hình biến môi trường:

```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/todolist"
$env:DB_USERNAME="postgres"
$env:DB_PASSWORD="123456"
$env:SWAGGER_UI_PATH="/swagger-ui"
$env:API_DOCS_PATH="/v3/api-docs"
```

### Bước 2: Chạy backend

Trên Windows:

```powershell
mvnw.cmd spring-boot:run
```

Hoặc:

```powershell
./mvnw spring-boot:run
```

### Bước 3: Truy cập

- API: `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui/index.html`

## 7. Xử lý lỗi

Dự án có xử lý exception chung thông qua `GlobalExceptionHandler` để trả về response phù hợp cho:

- dữ liệu không hợp lệ
- tài nguyên không tồn tại
- lỗi nghiệp vụ

## 8. Ghi chú

- Backend hiện đang dùng PostgreSQL.
- Nếu bạn muốn dùng local frontend, cần đổi URL backend trong frontend sang `http://localhost:8080`.
