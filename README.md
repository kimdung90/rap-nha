# Rạp Nhà — Shortcut APK cho Mi Box (mở thẳng bằng Cốc Cốc)

Gói này gồm cả **trang web phim (`index.html`)** và **bộ tạo app Shortcut `.apk` tự động trên GitHub Actions** — không cần cài Android Studio trên máy tính.

## Ưu điểm
- Có icon & banner **Rạp Nhà** riêng ngay trên màn hình chính Mi Box (`LEANBACK_LAUNCHER`).
- Bấm vào là mở thẳng link web bằng **Cốc Cốc TV / Cốc Cốc TV Lite / Cốc Cốc** (nếu không có sẽ tự mở bằng trình duyệt mặc định).
- Giữ nguyên trình chặn quảng cáo và tiến độ `localStorage` trên Cốc Cốc.

## Cách dùng (khoảng 3 phút)
1. **Giải nén** file zip này.
2. Tạo kho **Public** mới trên GitHub (ví dụ: `rap-nha`).
3. Upload **toàn bộ file & thư mục** đã giải nén lên kho đó (đảm bảo có cả thư mục `.github/workflows/build-apk.yml`), rồi bấm **Commit changes**.
4. Bật **GitHub Pages**: vào **Settings → Pages → Branch: `main` / `(root)` → Save**.
5. Vào tab **Actions** trên GitHub: chờ workflow **Build Rap Nha Mi Box APK** chạy xong (dấu tick xanh khoảng 1–2 phút). Workflow sẽ **tự động điền đúng link GitHub Pages của bạn** vào app trước khi đóng gói.
6. Bấm vào lần chạy đó, kéo xuống mục **Artifacts** → tải **RapNha-MiBox-Shortcut-APK** về và giải nén để lấy file `app-debug.apk`.
7. Gửi `app-debug.apk` lên Mi Box bằng app **Send Files to TV** và cài đặt (cho phép cài từ nguồn không xác định nếu Mi Box hỏi).

## Muốn sửa danh sách phim sau này?
Chỉ cần sửa mảng `DEFAULT_MOVIES` trong file `index.html` trên GitHub. Bạn **không cần cài lại file APK** vì shortcut luôn mở phiên bản mới nhất trên GitHub Pages.
