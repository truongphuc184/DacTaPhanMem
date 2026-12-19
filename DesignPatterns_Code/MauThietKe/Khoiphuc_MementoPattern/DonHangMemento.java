public class DonHangMemento {
    private final String tenMon;
    private final String ghiChu;
    private final double giaTien;

    public DonHangMemento(String tenMon, String ghiChu, double giaTien) {
        this.tenMon = tenMon;
        this.ghiChu = ghiChu;
        this.giaTien = giaTien;
    }

    public String getTenMon() { return tenMon; }
    public String getGhiChu() { return ghiChu; }
    public double getGiaTien() { return giaTien; }
}