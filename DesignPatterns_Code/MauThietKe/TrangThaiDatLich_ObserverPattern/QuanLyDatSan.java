import java.util.ArrayList;
import java.util.List;

public class QuanLyDatSan {
    private List<NguoiNhanThongBao> danhSachNhanTen = new ArrayList<>();

    // Đăng ký nhận thông báo
    public void dangKy(NguoiNhanThongBao observer) {
        danhSachNhanTen.add(observer);
    }

    // Hủy đăng ký nhận thông báo
    public void huyDangKy(NguoiNhanThongBao observer) {
        danhSachNhanTen.remove(observer);
    }

    // Phát thông báo tới tất cả các Observer trong danh sách
    public void thongBaoTienTrinh(String thongBao) {
        for (NguoiNhanThongBao observer : danhSachNhanTen) {
            observer.capNhat(thongBao);
        }
    }

    // Hành động hủy sân kích hoạt thông báo tự động
    public void huySan(String tenSan) {
        System.out.println("=== CO THAY DOI: SAN " + tenSan + " VUA DUOC HUY LICH ===");
        thongBaoTienTrinh("San " + tenSan + " hien dang TRONG");
    }
}