public class PhepTru implements BieuThuc {
    private BieuThuc bieuThucTrai;
    private BieuThuc bieuThucPhai;

    public PhepTru(BieuThuc trai, BieuThuc phai) {
        this.bieuThucTrai = trai;
        this.bieuThucPhai = phai;
    }

    @Override
    public double tinhGiaTri() {
        return bieuThucTrai.tinhGiaTri() - bieuThucPhai.tinhGiaTri();
    }
}