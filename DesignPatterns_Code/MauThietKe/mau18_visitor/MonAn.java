public class MonAn implements SanPham {
    private String ten;
    private double gia;

    public MonAn(String ten, double gia) {
        this.ten = ten;
        this.gia = gia;
    }

    public String getTen() { return ten; }
    public double getGia() { return gia; }

    @Override
    public void accept(KhachTham visitor) {
        visitor.thamMonAn(this); // Cho phép khách thăm xử lý Món ăn
    }
}