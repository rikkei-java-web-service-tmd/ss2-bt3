# Bài 3 - Item API: HTTP Status Code và Content Negotiation

## Phân tích logic

HTTP Status Code giúp client hiểu rõ kết quả xử lý của mỗi request. Thay vì chỉ nhìn vào body trả về, client có thể dựa vào status code để biết request thành công, tạo mới thành công, không tìm thấy dữ liệu, hoặc xảy ra lỗi.

---

## HTTP Status Code quan trọng

| Status Code | Ý nghĩa | Trường hợp sử dụng |
|-------------|---------|-------------------|
| `200 OK` | Request thành công | Lấy dữ liệu hoặc cập nhật Item thành công |
| `201 Created` | Tạo mới thành công | Tạo Item mới bằng `POST` |
| `204 No Content` | Thành công, không có body | Xóa Item thành công |
| `404 Not Found` | Không tìm thấy tài nguyên | Client yêu cầu một Item không tồn tại |

Nếu API trả về `null` hoặc `{}` thay vì `ResponseEntity` với `HttpStatus.NOT_FOUND`, client sẽ khó biết dữ liệu thật sự không tồn tại hay server trả về dữ liệu rỗng. Điều này làm cho việc xử lý lỗi phía frontend/mobile trở nên **không rõ ràng**, dễ gây lỗi logic.

---

## Vai trò của Content Negotiation

Content Negotiation cho phép client chọn định dạng dữ liệu mong muốn thông qua header `Accept`.

**Trả về JSON:**

```http
Accept: application/json
```

**Trả về XML:**

```http
Accept: application/xml
```

Mặc định Spring Boot hỗ trợ JSON thông qua Jackson. Tuy nhiên, để trả về XML, cần thêm thư viện sau vào `build.gradle`:

```groovy
implementation 'com.fasterxml.jackson.dataformat:jackson-dataformat-xml'
```

Thư viện này giúp Spring Boot chuyển đổi object Java sang XML. Annotation `@JacksonXmlRootElement` giúp xác định phần tử gốc của XML khi serialize object.

---

## API Endpoints

**Base URL:** `/api/v1/items`

| Phương thức | Endpoint | Mục đích | Status Code trả về |
|-------------|----------|----------|--------------------|
| `GET` | `/api/v1/items/{id}` | Lấy thông tin Item theo ID | `200`, `404` |
| `POST` | `/api/v1/items` | Tạo mới Item | `201` |
| `PUT` | `/api/v1/items/{id}` | Cập nhật Item theo ID | `200`, `404` |
| `DELETE` | `/api/v1/items/{id}` | Xóa Item theo ID | `204`, `404` |