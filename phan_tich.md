- **`VIP` (thành công)** → log **INFO** vì đây là luồng hoạt động bình thường và đáng theo dõi.


- **Mã nhập sai / mã hết hạn** → log **WARN** vì đây là lỗi do **khách hàng thao tác sai** (không phải lỗi hệ thống),
  cần biết nhưng không nên “đánh đồng” như sự cố nghiêm trọng.


- **Lỗi chết logic / database / hệ thống** → log **ERROR** vì đây là lỗi nội bộ ảnh hưởng nghiệp vụ,
  cần ưu tiên để sếp lọc và xử lý khẩn.