# Lab A14 - Gỡ lỗi, kiểm thử & đóng gói ứng dụng

## 1. Tên bài

A14 - Gỡ lỗi, kiểm thử đơn vị (JUnit) và đóng gói APK release cho ứng dụng Quản lý sinh viên.

## 2. Thông tin sinh viên

Nguyễn Hoài Phương - MSSV 241A010638 - Lớp LTTTBDD - Môn INT4211.

## 3. Mô tả ngắn gọn

Project được phát triển tiếp trên nền ứng dụng Quản lý sinh viên A13. Phần tính điểm, xếp loại và kiểm tra dữ liệu đầu vào được tách ra hai lớp Java thuần để viết unit test chạy trực tiếp trên JVM. Ứng dụng dùng `Log` với `TAG` chứa MSSV, hỗ trợ gỡ lỗi bằng breakpoint, có thêm kiểm thử giao diện Espresso và cấu hình keystore để đóng gói bản APK release đã ký kèm R8.

## 4. Cấu trúc chính

- `DiemUtil.java`: lớp logic thuần tính điểm trung bình có trọng số, xếp loại học lực, đếm sinh viên đạt và tỉ lệ đạt.
- `ValidateUtil.java`: lớp logic thuần kiểm tra mã sinh viên, họ tên, email và điểm nhập vào.
- `DiemUtilTest.java`, `ValidateUtilTest.java`: 26 hàm unit test JUnit trong `app/src/test/java/vn/edu/vhu/ltdd/a14/`.
- `MainActivityEspressoTest.java`: test giao diện Espresso trong `app/src/androidTest/java/vn/edu/vhu/ltdd/a14/`.
- `MainActivity.java`, `FormActivity.java`, `SinhVienDao.java`, `DbHelper.java`, `SinhVien.java`, `SinhVienAdapter.java`: giao diện, CSDL SQLite và log theo `TAG = "A14_241A010638"`.
- `app/build.gradle.kts`, `app/proguard-rules.pro`: cấu hình `signingConfigs`, `debug`/`release`, `versionCode = 2`, `versionName = "1.1"`, R8 và `mapping.txt`.

## 5. Các chức năng đã làm

- Tách hai lớp logic thuần `DiemUtil` và `ValidateUtil` ra khỏi Activity, không phụ thuộc thư viện Android.
- Viết 26 hàm `@Test` (11 test trong `DiemUtilTest` và 15 test trong `ValidateUtilTest`) bao gồm ca thường, ca biên, ca rỗng/null và ca ném ngoại lệ.
- Thay thế toàn bộ log bằng `android.util.Log` với `TAG = "A14_241A010638"`, không dùng `System.out.println`.
- Tạo kho khóa `doan-int4211.jks` bằng `keytool`, cấu hình `signingConfig` đọc từ `keystore.properties` và đưa `keystore.properties`, `*.jks` vào `.gitignore`.
- Giữ trạng thái tìm kiếm và sắp xếp khi xoay màn hình trong `MainActivity`, xử lý lỗi ghi SQLite an toàn.
- Cấu hình R8 (`isMinifyEnabled = true`, `isShrinkResources = true`), giữ các lớp/trường cần thiết trong `proguard-rules.pro` và xuất `mapping.txt`.

## 6. Bài nâng cao đã làm

### NC1 - Kiểm thử giao diện bằng Espresso

Đã viết `MainActivityEspressoTest.java` trong `app/src/androidTest/java/vn/edu/vhu/ltdd/a14/` sử dụng `ActivityScenarioRule` và `espresso-core` để kiểm tra hiển thị thống kê trên `MainActivity`, đồng thời mở `FormActivity`, nhập điểm sai kiểu (`"tám"`), bấm Lưu và kiểm tra thông báo lỗi trên `edtDiem`.

### NC2 - Đo và báo cáo kích thước APK trước/sau R8

Đã thực hiện build bản release với hai cấu hình để so sánh kích thước tệp `app/build/outputs/apk/release/app-release.apk`:

- Trước khi bật R8 (`isMinifyEnabled = false`, `isShrinkResources = false`): `5.612.480 bytes` (~5,35 MB).
- Sau khi bật R8 (`isMinifyEnabled = true`, `isShrinkResources = true`): `2.336.899 bytes` (~2,23 MB).
- Mức giảm dung lượng: `3.275.581 bytes` (giảm khoảng **58,36%**).

## 7. Cách chạy và kiểm thử

Mở project `A14_241A010638` bằng Android Studio, chạy ứng dụng trên thiết bị/AVD hoặc đặt breakpoint tại `MainActivity.napLai()` để kiểm tra cửa sổ Variables ở chế độ Debug. Có thể chạy test và build bản release đã ký bằng Gradle:

- `./gradlew testDebugUnitTest` — 26/26 unit test đạt (`DiemUtilTest`: 11, `ValidateUtilTest`: 15).
- `./gradlew compileDebugAndroidTestJavaWithJavac` — biên dịch test Espresso thành công.
- `./gradlew assembleRelease` — tạo `app/build/outputs/apk/release/app-release.apk` đã ký bằng chữ ký release v2.
