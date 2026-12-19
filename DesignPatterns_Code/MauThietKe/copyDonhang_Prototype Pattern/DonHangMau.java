import java.util.ArrayList;
import java.util.List;

public class DonHangMau implements DonHangPrototype {
    private String tenKhachHang;
    private String diaChiGiao;
    private List<String> danhSachMonAn;
    private double tongTien;

    public DonHangMau(String tenKhachHang, String diaChiGiao) {
        this.tenKhachHang = tenKhachHang;
        this.diaChiGiao = diaChiGiao;
        this.danhSachMonAn = new ArrayList<>();
        this.tongTien = 0;
    }

    public void themMon(String tenMon, double gia) {
        danhSachMonAn.add(tenMon);
        tongTien += gia;
    }

    public void setTenKhachHang(String tenKhachHang) {
        this.tenKhachHang = tenKhachHang;
    }

    // Cài đặt phương thức sao chép (Deep Copy)
    @Override
    public DonHangPrototype saoChep() {
        DonHangMau donHangMoi = new DonHangMau(this.tenKhachHang, this.diaChiGiao);
        donHangMoi.danhSachMonAn = new ArrayList<>(this.danhSachMonAn);
        donHangMoi.tongTien = this.tongTien;
        return donHangMoi;
    }

    public void hienThiThongTin() {
        System.out.println("Don hang cua: " + tenKhachHang + " | Dia chi: " + diaChiGiao);
        System.out.println("Danh sach mon: " + danhSachMonAn);
        System.out.println("Tong tien: " + (long)tongTien + " VND");
    }
}