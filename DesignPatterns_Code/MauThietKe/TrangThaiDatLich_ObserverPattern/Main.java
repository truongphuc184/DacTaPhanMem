public class Main {
    public static void main(String[] args) {
        // Tạo chủ thể quản lý đặt sân
        QuanLyDatSan quanLy = new QuanLyDatSan();

        // Tạo các đối tượng đăng ký nhận thông báo
        NguoiNhanThongBao leTan = new BoPhanLeTan();
        NguoiNhanThongBao kyThuat = new BoPhanKyThuat();
        NguoiNhanThongBao khach1 = new KhachHangCho("Anh An");
        NguoiNhanThongBao khach2 = new KhachHangCho("Anh Binh");

        // Đăng ký danh sách nhận tin
        quanLy.dangKy(leTan);
        quanLy.dangKy(kyThuat);
        quanLy.dangKy(khach1);
        quanLy.dangKy(khach2);

        // Giả lập sự kiện hủy sân 7 - Số 1
        quanLy.huySan("7 - So 1");
    }
}