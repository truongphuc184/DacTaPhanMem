public class VndToUsdAdapter implements CongThanhToanVND {
    private DichVuPayPal payPal;

    // Nhận đối tượng PayPal vào Adapter
    public VndToUsdAdapter(DichVuPayPal payPal) {
        this.payPal = payPal;
    }

    @Override
    public void thanhToanVND(double soTienVND) {
        // Tự động quy đổi VND sang USD (Tỷ giá giả định: 1 USD = 25.000 VND)
        double soTienUSD = soTienVND / 25000.0;
        System.out.println("-> [Adapter]: Da quy doi " + (long)soTienVND + " VND thanh " + soTienUSD + " USD.");
        
        // Gọi dịch vụ PayPal với số tiền USD đã quy đổi
        payPal.sendPaymentUSD(soTienUSD);
    }
}