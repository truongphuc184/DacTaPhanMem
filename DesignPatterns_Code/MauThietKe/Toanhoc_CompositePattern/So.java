public class So implements BieuThuc {
    private double giaTri;

    public So(double giaTri) {
        this.giaTri = giaTri;
    }

    @Override
    public double tinhGiaTri() {
        return giaTri;
    }
}