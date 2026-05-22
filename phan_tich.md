# Phân tích bài toán

@Before Advice chỉ được thực thi trước phương thức gốc, nhưng nó không có quyền kiểm soát luồng thực thi của method đó.

Trong đoạn code ban đầu:
- Advice chỉ dùng System.out.println() để in cảnh báo.
- Sau khi in xong, chương trình vẫn tiếp tục chạy bình thường.
- Vì không có ngoại lệ nào được ném ra nên Spring AOP hiểu rằng quá trình kiểm tra đã thành công.

Kết quả:
- Method addProduct() vẫn được gọi.
- Dữ liệu vẫn bị thêm dù user không có quyền ADMIN.

Để chặn hoàn toàn phương thức gốc:
- Phải ném ra RuntimeException hoặc AccessDeniedException.
- Khi exception xuất hiện, luồng chương trình sẽ bị ngắt ngay lập tức.
- Method gốc sẽ không được thực thi nữa.

Đây là cách phổ biến để xử lý phân quyền trong AOP.