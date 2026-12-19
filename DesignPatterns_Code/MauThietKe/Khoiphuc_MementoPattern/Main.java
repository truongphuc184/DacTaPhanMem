public class Main {
    public static void main(String[] args) {
        System.out.println("=== KIEM THU MEMENTO PATTERN (UNDO DON HANG SHOPEEFOOD) ===\n");

        DonHangShopee donHang = new DonHangShopee();
        LichSuDonHang lichSu = new LichSuDonHang();

        // Bước 1: Khách đặt Trà sữa mặc định
        donHang.setDonHang("Tra sua Tran chau", "70% duong, 50% da", 30000);
        System.out.println("1. Khach hang tao don lan dau:");
        donHang.hienThi();
        lichSu.luuSnapshot(donHang.luuTrangThai()); // Lưu trạng thái 1

        System.out.println("\n----------------------------------------\n");

        // Bước 2: Khách đổi ý sửa thành Trà sữa đặc biệt
        donHang.setDonHang("Tra sua Dac biet (Size L)", "100% duong, khong da", 45000);
        System.out.println("2. Khach hang thay doi cau hinh don hang:");
        donHang.hienThi();

        System.out.println("\n----------------------------------------\n");

        // Bước 3: Khách bấm Undo (Trở lại cấu hình cũ trước đó)
        System.out.println("3. Khach hang bam nut UNDO (Quay lai don truoc):");
        donHang.khoiPhucTrangThai(lichSu.undo());
        donHang.hienThi();
    }
}