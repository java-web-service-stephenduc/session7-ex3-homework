# Phân tích bài 3 - Bảo mật động bằng Custom Annotation

## Định nghĩa Input / Output

### Input
- Yêu cầu gọi các hàm giao dịch trong `TransactionService`:
  - `withdraw(double amount, String otp)`
  - `transfer(String toUser, double amount, String otp)`
  - `getBalance(String accountId)`
- Dữ liệu OTP từ client có thể:
  - Hợp lệ (ví dụ: `123456`)
  - Sai mã
  - Rỗng (`""`, `"   "`) hoặc `null`

### Output
- `withdraw`, `transfer`:
  - OTP hợp lệ -> trả về thông báo thành công.
  - OTP rỗng/null -> ném `IllegalArgumentException` để báo lỗi dữ liệu đầu vào.
  - OTP sai -> ném `RuntimeException` để chặn giao dịch nhạy cảm.
- `getBalance`:
  - Không bị áp OTP, trả về kết quả bình thường.

## Tại sao Custom Annotation tối ưu hơn pointcut theo tên hàm?

1. **Rõ nghĩa nghiệp vụ**
   - `@RequiresOTP` thể hiện trực tiếp: method này cần OTP.
   - Đọc code là thấy ngay quy tắc bảo mật, không phải đoán qua tên hàm.

2. **Giảm phụ thuộc quy ước đặt tên**
   - Pointcut theo tên (ví dụ `withdraw*`, `transfer*`) dễ vỡ khi đổi tên method.
   - Annotation không bị ảnh hưởng bởi việc refactor tên method.

3. **Mở rộng an toàn**
   - Khi có giao dịch mới, chỉ cần gắn annotation, không sửa regex pointcut.
   - Giảm rủi ro bỏ sót method nhạy cảm.

4. **Tách biệt concern tốt hơn**
   - Security được tập trung trong Aspect.
   - Service chỉ giữ logic kinh doanh, tránh lặp if `verifyOtp(...)`.

