public class ThanhToanTheTinDung implements ChienLuocThanhToan {
    @Override
    public void thanhToan(int soTien) {
        System.out.println("-> Da thanh toan " + soTien + " VND qua The Tin Dung (Credit Card).");
    }
}