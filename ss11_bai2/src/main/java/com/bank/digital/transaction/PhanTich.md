Trong phương thức updateStock, có 03 lỗi logic chính:

Quên lưu dữ liệu: Thiếu dòng productRepository.save(product). Mọi thay đổi về newStock chỉ nằm trên bộ nhớ (RAM), không được cập nhật xuống cơ sở dữ liệu.

Lỗi xử lý tồn kho âm: Khi newStock < 0, hệ thống ném ra IllegalStateException. Tuy nhiên, đây là lỗi do dữ liệu đầu vào từ phía người dùng/nghiệp vụ, nên sử dụng IllegalArgumentException để đồng nhất với lỗi "Product not found".

Thiếu tính nguyên tử (Atomicity): Trong môi trường thực tế, nếu không có @Transactional, việc đọc xong mới tính toán rồi mới lưu có thể dẫn đến sai lệch nếu có nhiều người cùng cập nhật một lúc (Race condition).