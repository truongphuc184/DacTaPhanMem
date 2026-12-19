public class DonHang {
    private String tenSanPham;
    private int tongTien;
    private ChienLuocThanhToan chienLuocThanhToan;

    public DonHang(String tenSanPham, int tongTien) {
        this.tenSanPham = tenSanPham;
        this.tongTien = tongTien;
    }

    // Cho phép thay đổi chiến lược thanh toán linh hoạt lúc chạy
    public void setChienLuocThanhToan(ChienLuocThanhToan chienLuocThanhToan) {
        this.chienLuocThanhToan = chienLuocThanhToan;
    }

    public void thucHienThanhToan() {
        System.out.println("Dang xu ly don hang: " + tenSanPham + " (Tong tien: " + tongTien + " VND)");
        if (chienLuocThanhToan == null) {
            System.out.println("Vui long chọn phuong thuc thanh toan!");
        } else {
            chienLuocThanhToan.thanhToan(tongTien);
        }
        System.out.println("------------------------------------------");
    }
}