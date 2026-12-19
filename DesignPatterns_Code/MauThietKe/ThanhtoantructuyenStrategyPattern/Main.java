public class Main {
    public static void main(String[] args) {
        // Đơn hàng 1: Khách chọn thanh toán bằng Thẻ tín dụng
        DonHang donHang1 = new DonHang("Dien thoai iPhone", 15000000);
        donHang1.setChienLuocThanhToan(new ThanhToanTheTinDung());
        donHang1.thucHienThanhToan();

        // Đơn hàng 2: Khách chọn thanh toán bằng Ví MoMo
        DonHang donHang2 = new DonHang("Tai nghe Bluetooth", 800000);
        donHang2.setChienLuocThanhToan(new ThanhToanMoMo());
        donHang2.thucHienThanhToan();
    }
}