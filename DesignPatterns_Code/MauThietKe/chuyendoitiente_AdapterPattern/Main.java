public class Main {
    public static void main(String[] args) {
        System.out.println("=== KIEM THU ADAPTER PATTERN ===");

        // Dịch vụ PayPal mới
        DichVuPayPal payPal = new DichVuPayPal();

        // Dùng Adapter để ứng dụng cũ làm việc được với PayPal
        CongThanhToanVND thanhToan = new VndToUsdAdapter(payPal);

        // Hệ thống cũ chỉ cần truyền số tiền VND (Ví dụ: 500.000 VND)
        System.out.println("Khach hang thuc hien thanh toan 500.000 VND:");
        thanhToan.thanhToanVND(500000);
    }
}