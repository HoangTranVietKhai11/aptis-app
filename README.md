# Aptis Master - Android App

Ứng dụng hướng dẫn học tiếng Anh theo chuẩn bài thi Aptis, được thiết kế với giao diện hiện đại, quy trình học cá nhân hóa và các tính năng hỗ trợ offline hoàn toàn.

## 🚀 Tính năng nổi bật

- **MVVM Architecture**: Kiến trúc chuẩn giúp mã nguồn dễ bảo trì và mở rộng.
- **Offline-First**: Dữ liệu lưu trữ local (JSON & SQLite) cho phép học mọi lúc mọi nơi.
- **Gamification**: Hệ thống XP, Level và Streak giúp tạo động lực học tập hàng ngày.
- **Tích hợp Flashcards**: Học từ vựng thông thạo với phương pháp thẻ ghi nhớ.
- **Mock Test**: Bài thi mẫu đúng chuẩn format Aptis.
- **Material Design 3**: UI được thiết kế theo phong cách Dark Mode chuyên nghiệp.

## 🛠️ Công nghệ sử dụng

- **Kotlin**: Ngôn ngữ lập trình chính.
- **Navigation Component**: Quản lý điều hướng mượt mà.
- **Room Database**: Lưu trữ tiến độ học tập và lịch sử thi.
- **Gson**: Xử lý dữ liệu từ các file JSON assets.
- **Lottie**: Những chuyển động animation bắt mắt.
- **ViewBinding**: Truy cập view an toàn và hiệu quả.

## 📂 Cấu trúc dự án

- `data/`: Model, Local (DB/Prefs) và Repository.
- `ui/`: Các module hiển thị (Home, Vocabulary, Grammar, v.v.).
- `viewmodel/`: Xử lý logic nghiệp vụ cho từng màn hình.
- `utils/`: Các hàm tiện ích mở rộng và helper.
- `assets/`: File dữ liệu thô (Vocabulary, Grammar, Listening, Test).

## 🏁 Hướng dẫn chạy ứng dụng

1. **Clone project** về máy tính của bạn.
2. Mở **Android Studio** (phiên bản Giraffe trở lên).
3. Chọn **Open Project** và dẫn tới thư mục `aptis-app`.
4. Đợi Gradle đồng bộ và nhấn **Run** trên thiết bị giả lập hoặc máy thật (API 26+).

---
*Phát triển bởi Seniors and AI Engineering Team.*
