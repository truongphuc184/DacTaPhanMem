public class KhachHang extends ThanhVien {
    public KhachHang(ShopeeFoodMediator trungTam, String ten) {
        super(trungTam, ten);
    }

    @Override
    public void gui(String thongBao) {
        System.out.println("[KHACH HANG - " + ten + "] Gui: " + thongBao);
        trungTam.guiThongBao(thongBao, this);
    }

    @Override
    public void nhan(String thongBao) {
        System.out.println("-> [KHACH HANG - " + ten + "] Nhan thong bao: " + thongBao);
    }
}