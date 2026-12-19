public class Main {
    public static void main(String[] args) {
        System.out.println("=== KIEM THU TRANG THAI DON HANG SHOPEEFOOD ===\n");

        // Đơn 1: Đặt Trà sữa Trân châu và thực hiện quy trình giao thành công
        DonHangShopee don1 = new DonHangShopee("Tra sua Tran chau");
        
        System.out.println("1. Tai xe nhan don va bat dau giao:");
        don1.giaoHang();

        System.out.println("\n2. Thuc hien thu HUY DON khi dang giao:");
        don1.huyDon();

        System.out.println("\n3. Khach hang nhan do va HOAN THANH:");
        don1.hoanThanh();

        System.out.println("\n----------------------------------------\n");

        // Đơn 2: Đặt Cơm tấm nhưng khách đổi ý bấm hủy sớm
        DonHangShopee don2 = new DonHangShopee("Com tam Suon Bi Cha");
        
        System.out.println("1. Khach hang bam HUY DON ngay khi vua dat:");
        don2.huyDon();
    }
}