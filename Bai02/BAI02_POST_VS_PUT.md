# Gửi Đơn Hàng Mới: POST hay PUT?

## 1. So sánh POST và PUT

| Tiêu chí | POST | PUT |
|---|---|---|
| Mục đích | Tạo một tài nguyên mới dưới quyền quản lý của server | Tạo mới hoặc cập nhật tài nguyên tại một URI xác định |
| Ai quyết định `resource id` | Server thường tự sinh `id` | Client thường chỉ rõ URI hoặc `id` của tài nguyên |
| Idempotent | Không idempotent. Gửi lặp lại có thể tạo nhiều tài nguyên mới | Idempotent. Gửi lại nhiều lần cùng dữ liệu thường cho kết quả cuối giống nhau |
| Khi nào dùng | Khi cần tạo mới dữ liệu, server sinh `id` | Khi client đã biết trước tài nguyên cần tạo/cập nhật và muốn ghi đè toàn bộ trạng thái |

## 2. Kết luận: ai đúng?

Đồng nghiệp B đúng.

Vì bài toán này là **tạo một đơn hàng mới**. Hệ thống tự sinh `orderId` bằng UUID, còn client chỉ gửi dữ liệu đơn hàng trong body. Trường hợp chuẩn là:

- `POST /api/v1/orders`
- nhận dữ liệu bằng `@RequestBody`
- server tạo mới `orderId`
- trả về đơn hàng hoàn chỉnh

Đồng nghiệp A chưa đúng trong ngữ cảnh này. `PUT` phù hợp khi client biết rõ tài nguyên sẽ nằm ở đâu, ví dụ `PUT /api/v1/orders/{orderId}`, và thường dùng để tạo hoặc thay thế tài nguyên ở đúng URI đó. Ở bài này client không tự chọn `orderId`, nên `PUT` không phải lựa chọn phù hợp.

## 3. Tóm tắt ngắn

- `POST` = tạo mới tài nguyên do server quản lý.
- `PUT` = tạo/cập nhật tài nguyên tại URI xác định.
- Bài này là tạo đơn hàng mới, nên dùng `POST`.
