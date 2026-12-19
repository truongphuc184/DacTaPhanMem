public class ThemKem extends ToppingDecorator {
    public ThemKem(DoUong doUong) {
        super(doUong);
    }

    @Override
    public String getMoTa() {
        return doUong.getMoTa() + " + Kem";
    }

    @Override
    public double tinhGia() {
        return doUong.tinhGia() + 10000; // +10.000đ
    }
}