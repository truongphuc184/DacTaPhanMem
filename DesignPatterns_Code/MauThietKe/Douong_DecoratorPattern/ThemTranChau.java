public class ThemTranChau extends ToppingDecorator {
    public ThemTranChau(DoUong doUong) {
        super(doUong);
    }

    @Override
    public String getMoTa() {
        return doUong.getMoTa() + " + Tran chau";
    }

    @Override
    public double tinhGia() {
        return doUong.tinhGia() + 7000; // +7.000đ
    }
}