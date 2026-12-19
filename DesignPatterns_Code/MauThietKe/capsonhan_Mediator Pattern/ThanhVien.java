public abstract class ThanhVien {
    protected ShopeeFoodMediator trungTam;
    protected String ten;

    public ThanhVien(ShopeeFoodMediator trungTam, String ten) {
        this.trungTam = trungTam;
        this.ten = ten;
    }

    public String getTen() {
        return ten;
    }

    public abstract void gui(String thongBao);
    public abstract void nhan(String thongBao);
}