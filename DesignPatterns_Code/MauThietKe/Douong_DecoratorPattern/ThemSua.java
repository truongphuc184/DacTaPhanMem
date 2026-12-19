public class ThemSua extends ToppingDecorator {
    public ThemSua(DoUong doUong) {
        super(doUong);
    }

    @Override
    public String getMoTa() {
        return doUong.getMoTa() + " + Sua";
    }

    @Override
    public double tinhGia() {
        return doUong.tinhGia() + 5000; // +5.000đ
    }
}