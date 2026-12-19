public class TrungTamShopeeFood implements ShopeeFoodMediator {
    private KhachHang khachHang;
    private NhaHang nhaHang;
    private TaiXe taiXe;

    public void setKhachHang(KhachHang khachHang) {
        this.khachHang = khachHang;
    }

    public void setNhaHang(NhaHang nhaHang) {
        this.nhaHang = nhaHang;
    }

    public void setTaiXe(TaiXe taiXe) {
        this.taiXe = taiXe;
    }

    @Override
    public void guiThongBao(String thongBao, ThanhVien nguoiGui) {
        // Trung tâm tự điều phối tin nhắn tới đúng người nhận liên quan
        if (nguoiGui == khachHang) {
            nhaHang.nhan("Khach hang dat don: " + thongBao);
            taiXe.nhan("Co don hang moi can giao: " + thongBao);
        } else if (nguoiGui == nhaHang) {
            khachHang.nhan("Quan da lam xong mon, dang cho tai xe lay.");
            taiXe.nhan("Mon an da xong, vui long den lay!");
        } else if (nguoiGui == taiXe) {
            khachHang.nhan("Tai xe dang tren duong giao den ban!");
        }
    }
}