public class KhachHangCho implements NguoiNhanThongBao {
    private String tenKhachHang;

    public KhachHangCho(String tenKhachHang) {
        this.tenKhachHang = tenKhachHang;
    }

    @Override
    public void capNhat(String thongBao) {
        System.out.println("-> [SMS den " + tenKhachHang + "]: " + thongBao + " -> Co the dat san ngay!");
    }
}