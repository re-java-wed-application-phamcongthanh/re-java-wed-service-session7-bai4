| Tiêu chí | `@RestControllerAdvice` | `@AfterThrowing` (AOP) |
| --- | --- | --- |
| **Phạm vi hoạt động** | Tầng Controller (Web Layer). Chỉ bắt được lỗi khi request đi vào Controller và văng ngược ra khỏi Controller. | Bất kỳ tầng nào (Service, Repository, Component...) miễn là được định nghĩa trong Pointcut. |
| **Khả năng can thiệp đổi JSON trả về** | **Rất mạnh**. Đây là công cụ chuyên dụng để build HTTP Response, cho phép trả về các cấu trúc JSON custom (như map, object) và mã HTTP Status tùy ý. | **Không thể**. Aspect chỉ chặn được luồng chạy (intercept) nhưng không có quyền kiểm soát cấu trúc Response trả về cho trình duyệt (vì nó không có context HTTP). |
| **Khả năng ghi Log ngầm (Audit log)**| Kém. Nếu xử lý ghi log ở đây, log chỉ được ghi nếu lỗi phát sinh từ Controller. Các lỗi phát sinh và bị chặn/xử lý ngầm ở Service sẽ không tới được đây. | **Rất mạnh**. Cho phép ghi log chính xác tại thời điểm và lớp/phương thức ném ra ngoại lệ (Pointcut chính xác tới tầng Service/Repository), thu thập được toàn bộ ngữ cảnh và StackTrace. |
| **Lựa chọn áp dụng** | Dùng làm **HTTP Response** (gom mọi lỗi thành file JSON thống nhất báo về Client). | Dùng để làm **Audit Log** (ghi log bí mật, gửi alert ngầm cho Dev/Admin). |

**Kết luận:** Để đáp ứng yêu cầu của Trưởng nhóm, ta sẽ **kết hợp cả hai**:
1. Sử dụng `@AfterThrowing` ở tầng Service để ngay khi có Exception, hệ thống sẽ ghi log chi tiết (kèm StackTrace) ra file/console.
2. Để Exception tiếp tục văng ra (nổi lên) tầng Controller.
3. Sử dụng `@RestControllerAdvice` ở tầng Controller để "chụp" lấy Exception đó, đóng gói nó lại thành 1 chuỗi JSON gọn gàng (có `status`, `message`) và trả về cho Client, đảm bảo không bị lộ StackTrace ra ngoài Internet.
