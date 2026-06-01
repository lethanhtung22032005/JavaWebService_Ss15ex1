Phần 1 - Phân tích logic

Nguyên nhân gốc rễ là cấu hình hiện tại chỉ kiểm tra người dùng đã đăng nhập hay chưa, chứ không kiểm tra vai trò (role) của người dùng.

Trong cấu hình:

.authorizeHttpRequests(authorize -> authorize
.requestMatchers("/").permitAll()
.anyRequest().authenticated()
)

Luồng xử lý như sau:

Nếu truy cập / → được phép truy cập vì permitAll().

Tất cả các URL còn lại (/admin/orders, /user/profile, /public/products,...) đều khớp với:

.anyRequest().authenticated()
authenticated() chỉ yêu cầu người dùng đã đăng nhập thành công.
Sau khi tài khoản user đăng nhập, Spring Security xem người dùng là đã xác thực nên cho phép truy cập mọi URL còn lại, bao gồm cả /admin/orders.

Do chưa có quy tắc:

.requestMatchers("/admin/**").hasRole("ADMIN")

nên hệ thống không kiểm tra quyền ADMIN.

Kết quả: bất kỳ người dùng nào đã đăng nhập đều có thể truy cập /admin/orders, gây ra lỗ hổng phân quyền.