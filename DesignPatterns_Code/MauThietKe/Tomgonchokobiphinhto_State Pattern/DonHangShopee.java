public class DonHangShopee {
    private String tenMonAn;
    private TrangThaiDonHang trangThaiHienTai;

    public DonHangShopee(String tenMonAn) {
        this.tenMonAn = tenMonAn;
        // Đơn hàng mới tạo mặc định ở trạng thái Chờ tài xế
        this.trangThaiHienTai = new TrangThaiChoTaiXe();
        System.out.println("=== TAO DON SHOPEEFOOD: " + tenMonAn + " ===");
    }

    public void setTrangThai(TrangThaiDonHang trangThaiMoi) {
        this.trangThaiHienTai = trangThaiMoi;
    }

    public void huyDon() {
        trangThaiHienTai.huyDon(this);
    }

    public void giaoHang() {
        trangThaiHienTai.giaoHang(this);
    }

    public void hoanThanh() {
        trangThaiHienTai.hoanThanh(this);
    }
}