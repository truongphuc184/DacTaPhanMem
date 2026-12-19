public abstract class ToppingDecorator implements DoUong {
    protected DoUong doUong; // Đồ uống được bọc bên trong

    public ToppingDecorator(DoUong doUong) {
        this.doUong = doUong;
    }

    @Override
    public String getMoTa() {
        return doUong.getMoTa();
    }

    @Override
    public double tinhGia() {
        return doUong.tinhGia();
    }
}