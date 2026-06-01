Trong ứng dụng hiện tại, khi truy cập đường dẫn /products, người dùng có thể xem danh sách sản phẩm mà không cần đăng nhập vì project chưa được tích hợp Spring Security.

Controller hiện tại:

@RestController
public class ProductController {

    @GetMapping("/products")
    public List<String> getAllProducts() {
        return Arrays.asList(
                "Laptop Thinkpad",
                "Mouse Logitech",
                "Keyboard Akko"
        );
    }
}

Khi một request được gửi tới /products, Spring Boot sẽ:

Nhận request từ client.
DispatcherServlet tìm phương thức phù hợp trong Controller.
Thực thi phương thức getAllProducts().
Trả dữ liệu về cho người dùng.

Do project chưa thêm dependency:

<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
</dependency>

nên hệ thống không có:

Authentication (xác thực người dùng).
Authorization (phân quyền).
Login Form.
Security Filter Chain.

Nói cách khác, mọi request đều được chuyển trực tiếp đến Controller mà không trải qua bất kỳ bước kiểm tra bảo mật nào.

Đây chính là nguyên nhân gốc rễ khiến bất kỳ ai biết URL /products đều có thể truy cập dữ liệu sản phẩm.