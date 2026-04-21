Giải thích phần 1 - Scenario Analysis

Dưới đây là các tình huống hệ thống dễ lỗi nếu cấu hình sai kiến thức Session 12:

1) Ảnh avatar đặt sai thư mục tĩnh
- Sai cấu hình: Đặt ảnh trong `src/main/resources/templates/images` hoặc nơi khác thay vì `src/main/resources/static/images`.
- Hậu quả: Giao diện bảng vẫn hiện, nhưng cột ảnh bị vỡ (404), avatar không hiển thị.
- Cách xử lý đúng: Đặt ảnh vào đúng `static/images` và tham chiếu theo đường dẫn `/images/ten-file.jpg`.

2) Thiếu dependency web trong `build.gradle`
- Sai cấu hình: Quên thêm `spring-boot-starter-web`.
- Hậu quả: Ứng dụng không map được route Controller, không chạy đúng luồng MVC.
- Cách xử lý đúng: Khai báo `implementation 'org.springframework.boot:spring-boot-starter-web'` và reload Gradle.

3) Sai cổng chạy (port) gây xung đột
- Sai cấu hình: Để mặc định `8080` khi máy đang có ứng dụng khác chiếm cổng.
- Hậu quả: Ứng dụng khởi động thất bại với lỗi `Port already in use`.
- Cách xử lý đúng: Cấu hình riêng trong `application.properties`, ví dụ `server.port=8081`.

4) Sai context path làm truy cập nhầm URL
- Sai cấu hình: Đặt `server.servlet.context-path=/med-manager` nhưng truy cập `http://localhost:8081/doctors`.
- Hậu quả: Trình duyệt báo 404 vì thiếu tiền tố context path.
- Cách xử lý đúng: Truy cập đúng URL đầy đủ: `http://localhost:8081/med-manager/doctors`.

5) Tên template không khớp với giá trị return từ Controller
- Sai cấu hình: Controller trả về `"list-doctor"` nhưng file thật là `list-doctors.html`.
- Hậu quả: Spring báo lỗi không tìm thấy template.
- Cách xử lý đúng: Đồng bộ tên file trong `resources/templates` với chuỗi return của Controller.


