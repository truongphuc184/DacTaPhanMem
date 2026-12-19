public class Main {
    public static void main(String[] args) {
        System.out.println("=== KIEM THU SINGLETON PATTERN ===");

        // Lấy cấu hình ở bộ phận Đặt Sân
        CauHinhHeThong cauHinhDatSan = CauHinhHeThong.getInstance();
        System.out.println("Ten san: " + cauHinhDatSan.getTenSanBong());
        System.out.println("Ty le coc hien tai: " + (cauHinhDatSan.getTyLeDatCoc() * 100) + "%");

        // Thay đổi tỷ lệ cọc thành 50%
        System.out.println("\n-> Cap nhat ty le coc len 50%...");
        cauHinhDatSan.setTyLeDatCoc(0.5);

        // Lấy cấu hình ở bộ phận Thanh Toán
        CauHinhHeThong cauHinhThanhToan = CauHinhHeThong.getInstance();
        System.out.println("Ty le coc o Bo phan Thanh toan: " + (cauHinhThanhToan.getTyLeDatCoc() * 100) + "%");

        // Kiểm tra xem 2 biến có cùng trỏ vào 1 đối tượng không
        if (cauHinhDatSan == cauHinhThanhToan) {
            System.out.println("\n=> KET LUA: Ca 2 bo phan deu dung CHUNG 1 doi tuong duy nhat!");
        }
    }
}