public class Main {
    public static void main(String[] args) {
        System.out.println("=== KIEM THU BUILDER PATTERN ===\n");

        // Đơn 1: Đặt đơn đầy đủ các tùy chọn
        DonHangShopee don1 = new DonHangShopee.DonHangBuilder("Tra sua Tran chau", 2)
                .setSize("L")
                .setDiaChiGiao("123 Duong Le Loi, Q1")
                .setGhiChu("It duong, nhieu da")
                .setMaGiamGia("SHOPEE50K")
                .build();

        don1.hienThiThongTin();

        System.out.println("\n----------------------------------------\n");

        // Đơn 2: Đặt đơn đơn giản (chỉ có món, số lượng và địa chỉ)
        DonHangShopee don2 = new DonHangShopee.DonHangBuilder("Com tam Suon Bi", 1)
                .setDiaChiGiao("456 Duong Nguyen Hue, Q1")
                .build();

        don2.hienThiThongTin();
    }
}