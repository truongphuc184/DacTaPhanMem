public class DonHangShopee {
    private String tenMon;
    private String ghiChu;
    private double giaTien;

    public void setDonHang(String tenMon, String ghiChu, double giaTien) {
        this.tenMon = tenMon;
        this.ghiChu = ghiChu;
        this.giaTien = giaTien;
    }

    // Tạo bản lưu trạng thái hiện tại (Snapshot)
    public DonHangMemento luuTrangThai() {
        return new DonHangMemento(tenMon, ghiChu, giaTien);
    }

    // Khôi phục lại trạng thái từ Memento
    public void khoiPhucTrangThai(DonHangMemento memento) {
        if (memento != null) {
            this.tenMon = memento.getTenMon();
            this.ghiChu = memento.getGhiChu();
            this.giaTien = memento.getGiaTien();
        }
    }

    public void hienThi() {
        System.out.println("-> Don hang hien tai: " + tenMon + " | Ghi chu: " + ghiChu + " | Gia: " + (long)giaTien + " VND");
    }
}