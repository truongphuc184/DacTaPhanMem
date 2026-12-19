public class DatSanFacade {
    private SanBongService sanBong;
    private DenService den;
    private NuocService nuoc;
    private ThanhToanService thanhToan;

    public DatSanFacade() {
        this.sanBong = new SanBongService();
        this.den = new DenService();
        this.nuoc = new NuocService();
        this.thanhToan = new ThanhToanService();
    }

    public void datSanTronGoi(String tenSan, int soChaiNuoc, int soTien) {
        System.out.println("=== BAT DAU XU LY DAT SAN ===");
        sanBong.giuSan(tenSan);
        den.batDen(tenSan);
        nuoc.chuanBiNuoc(soChaiNuoc);
        thanhToan.thanhToan(soTien);
        System.out.println("=== HOAN TAT: SAN DA SAN SANG! ===");
    }
}