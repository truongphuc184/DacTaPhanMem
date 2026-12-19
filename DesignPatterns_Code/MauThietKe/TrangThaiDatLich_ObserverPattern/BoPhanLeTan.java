public class BoPhanLeTan implements NguoiNhanThongBao {
    @Override
    public void capNhat(String thongBao) {
        System.out.println("-> [Le Tan]: Da nhan thong bao: " + thongBao + " -> Dang cap nhat bang hien thi.");
    }
}