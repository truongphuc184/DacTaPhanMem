public class DonHangShopee {
    // Thuộc tính bắt buộc
    private String tenMon;
    private int soLuong;

    // Thuộc tính tùy chọn (có thể có hoặc không)
    private String size;
    private String diaChiGiao;
    private String ghiChu;
    private String maGiamGia;

    // Constructor PRIVATE - Chỉ Builder mới được gọi
    private DonHangShopee(DonHangBuilder builder) {
        this.tenMon = builder.tenMon;
        this.soLuong = builder.soLuong;
        this.size = builder.size;
        this.diaChiGiao = builder.diaChiGiao;
        this.ghiChu = builder.ghiChu;
        this.maGiamGia = builder.maGiamGia;
    }

    public void hienThiThongTin() {
        System.out.println("=== CHO TIET DON HANG SHOPEEFOOD ===");
        System.out.println("Mon an: " + tenMon + " (So luong: " + soLuong + ")");
        if (size != null) System.out.println("Size: " + size);
        if (diaChiGiao != null) System.out.println("Dia chi: " + diaChiGiao);
        if (ghiChu != null) System.out.println("Ghi chu: " + ghiChu);
        if (maGiamGia != null) System.out.println("Ma giam gia: " + maGiamGia);
    }

    // Lớp Builder bên trong (Static Inner Class)
    public static class DonHangBuilder {
        private String tenMon;
        private int soLuong;
        private String size;
        private String diaChiGiao;
        private String ghiChu;
        private String maGiamGia;

        // Constructor cho thuộc tính bắt buộc
        public DonHangBuilder(String tenMon, int soLuong) {
            this.tenMon = tenMon;
            this.soLuong = soLuong;
        }

        public DonHangBuilder setSize(String size) {
            this.size = size;
            return this;
        }

        public DonHangBuilder setDiaChiGiao(String diaChiGiao) {
            this.diaChiGiao = diaChiGiao;
            return this;
        }

        public DonHangBuilder setGhiChu(String ghiChu) {
            this.ghiChu = ghiChu;
            return this;
        }

        public DonHangBuilder setMaGiamGia(String maGiamGia) {
            this.maGiamGia = maGiamGia;
            return this;
        }

        // Hàm hoàn tất khởi tạo đối tượng
        public DonHangShopee build() {
            return new DonHangShopee(this);
        }
    }
}