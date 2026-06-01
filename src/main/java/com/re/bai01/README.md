# Phân tích vấn đề Code Tangling trong đo lường hiệu năng

Việc chèn code tính thời gian thủ công (`System.currentTimeMillis()`) vào từng phương thức vi phạm các nguyên tắc thiết kế cơ bản sau trong lập trình:

1. **Vi phạm nguyên tắc Separation of Concerns (SoC - Tách biệt mối quan tâm):** Việc ghi log và đo hiệu năng (Profiling) là một "cross-cutting concern" (mối quan tâm xuyên suốt). Nó không thuộc về logic nghiệp vụ lõi (Business Logic) của phương thức `processPayment`. Việc trộn lẫn chúng gây ra hiện tượng **Code Tangling** (mã lộn xộn).
2. **Vi phạm nguyên tắc Single Responsibility Principle (SRP - Đơn trách nhiệm):** Lớp `TransactionService` chỉ nên chịu trách nhiệm xử lý các nghiệp vụ giao dịch, không nên phải gánh thêm trách nhiệm đo lường thời gian thực thi của chính nó.
3. **Vi phạm nguyên tắc Don't Repeat Yourself (DRY):** Các dòng code khởi tạo thời gian, tính toán chênh lệch và in log bị lặp đi lặp lại (Code Scattering) ở mọi phương thức cần đo lường, dẫn đến việc cực kỳ khó bảo trì và mở rộng sau này.