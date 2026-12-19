public class Main {
    public static void main(String[] args) {
        System.out.println("=== CHUONG TRINH QUAN LY SINH VIEN (ITERATOR PATTERN) ===\n");

        DanhSachSinhVien quanLy = new DanhSachSinhVien();

        // 1. Chức năng: Thêm sinh viên vào danh sách
        System.out.println("--- 1. THEM SINH VIEN ---");
        quanLy.themSinhVien(new SinhVien("SV001", "Nguyen Van An", "CNTT1", 8.5));
        quanLy.themSinhVien(new SinhVien("SV002", "Tran Thi Binh", "CNTT1", 7.8));
        quanLy.themSinhVien(new SinhVien("SV003", "Le Hoang Cuong", "CNTT2", 9.0));

        // Lấy con trỏ Iterator
        Iterator iterator = quanLy.getIterator();

        // 2 & 4. Chức năng: Hiển thị danh sách & Kiểm tra kết thúc (hasNext)
        System.out.println("\n--- 2. HIEN THI DANH SACH BANG ITERATOR ---");
        while (iterator.hasNext()) {
            // 3. Chức năng: Duyệt sinh viên tiếp theo (next)
            SinhVien sv = (SinhVien) iterator.next();
            System.out.println(sv);
        }

        // Kiểm tra sau khi duyệt xong
        System.out.println("\nKiem tra con sinh vien nao chua duyet khong? " + iterator.hasNext());

        // 5. Chức năng: Đặt lại Iterator về vị trí đầu tiên
        System.out.println("\n--- 5. DAT LAI ITERATOR (RESET) VA DUYET LAI 1 SINH VIEN DAU ---");
        iterator.reset(); // Đưa vị trí con trỏ về 0
        
        if (iterator.hasNext()) {
            SinhVien svDauTien = (SinhVien) iterator.next();
            System.out.println("Sinh vien dau tien sau khi Reset: " + svDauTien);
        }
    }
}