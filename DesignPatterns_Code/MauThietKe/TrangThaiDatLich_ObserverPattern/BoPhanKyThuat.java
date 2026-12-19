public class BoPhanKyThuat implements NguoiNhanThongBao {
    @Override
    public void capNhat(String thongBao) {
        System.out.println("-> [Ky Thuat]: Da nhan thong bao: " + thongBao + " -> Kiem tra he thong den chieu sang.");
    }
}