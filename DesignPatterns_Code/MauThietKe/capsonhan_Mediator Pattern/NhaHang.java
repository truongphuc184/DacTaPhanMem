public class NhaHang extends ThanhVien {
    public NhaHang(ShopeeFoodMediator trungTam, String ten) {
        super(trungTam, ten);
    }

    @Override
    public void gui(String thongBao) {
        System.out.println("[NHA HANG - " + ten + "] Gui: " + thongBao);
        trungTam.guiThongBao(thongBao, this);
    }

    @Override
    public void nhan(String thongBao) {
        System.out.println("-> [NHA HANG - " + ten + "] Nhan thong bao: " + thongBao);
    }
}