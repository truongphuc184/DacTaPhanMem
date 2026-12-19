public class TaiXe extends ThanhVien {
    public TaiXe(ShopeeFoodMediator trungTam, String ten) {
        super(trungTam, ten);
    }

    @Override
    public void gui(String thongBao) {
        System.out.println("[TAI XE - " + ten + "] Gui: " + thongBao);
        trungTam.guiThongBao(thongBao, this);
    }

    @Override
    public void nhan(String thongBao) {
        System.out.println("-> [TAI XE - " + ten + "] Nhan thong bao: " + thongBao);
    }
}