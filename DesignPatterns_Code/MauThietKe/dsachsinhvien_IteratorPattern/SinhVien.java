public class SinhVien {
    private String maSV;
    private String hoTen;
    private String lop;
    private double diemTB;

    public SinhVien(String maSV, String hoTen, String lop, double diemTB) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.lop = lop;
        this.diemTB = diemTB;
    }

    @Override
    public String toString() {
        return "Ma SV: " + maSV + " | Ho ten: " + hoTen + " | Lop: " + lop + " | DTB: " + diemTB;
    }
}