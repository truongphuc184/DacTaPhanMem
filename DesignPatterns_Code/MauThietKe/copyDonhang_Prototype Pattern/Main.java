public class Main {
    public static void main(String[] args) {
        System.out.println("=== KIEM THU PROTOTYPE PATTERN (SAO CHEP DON HANG) ===\n");

        // 1. Tạo một đơn hàng mẫu ban đầu (Đơn hàng công ty mua hàng ngày)
        System.out.println("--- TAO DON HANG MAU BAN DAU ---");
        DonHangMau donHangGoc = new DonHangMau("Anh An (Cong ty A)", "123 Le Loi, Q1");
        donHangGoc.themMon("Com tam Suon Bi", 45000);
        donHangGoc.themMon("Tra sua Tran chau", 30000);
        donHangGoc.themMon("Canh kho qua", 15000);
        
        donHangGoc.hienThiThongTin();

        System.out.println("\n----------------------------------------\n");

        // 2. Nhân bản (Clone) đơn hàng cũ cho ngày hôm sau hoặc cho người khác
        System.out.println("--- SAO CHEP DON HANG CHO NGAY HOM SAU ---");
        DonHangMau donHangSaoChep = (DonHangMau) donHangGoc.saoChep();
        
        // Đổi tên người đặt mà không cần chọn lại danh sách món ăn
        donHangSaoChep.setTenKhachHang("Chi Binh (Cong ty A - Đat lai)");
        donHangSaoChep.hienThiThongTin();
    }
}