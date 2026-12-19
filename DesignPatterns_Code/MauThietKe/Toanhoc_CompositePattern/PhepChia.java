public class PhepChia implements BieuThuc {
    private BieuThuc bieuThucTrai;
    private BieuThuc bieuThucPhai;

    public PhepChia(BieuThuc trai, BieuThuc phai) {
        this.bieuThucTrai = trai;
        this.bieuThucPhai = phai;
    }

    @Override
    public double tinhGiaTri() {
        double phai = bieuThucPhai.tinhGiaTri();
        if (phai == 0) {
            throw new ArithmeticException("Loi: Khong the chia cho 0!");
        }
        return bieuThucTrai.tinhGiaTri() / phai;
    }
}