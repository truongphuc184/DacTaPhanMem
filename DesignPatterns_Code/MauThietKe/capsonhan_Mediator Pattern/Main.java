public class Main {
    public static void main(String[] args) {
        System.out.println("=== KIEM THU MEDIATOR PATTERN (SHOPEEFOOD MEDIATOR) ===\n");

        // 1. Khởi tạo trung tâm điều phối
        TrungTamShopeeFood tongDai = new TrungTamShopeeFood();

        // 2. Khởi tạo các bên tham gia
        KhachHang khach = new KhachHang(tongDai, "Anh An");
        NhaHang quan = new NhaHang(tongDai, "Cơm Tấm Sườn");
        TaiXe xiem = new TaiXe(tongDai, "Tài xế Bảo");

        // Đăng ký các bên vào trung tâm
        tongDai.setKhachHang(khach);
        tongDai.setNhaHang(quan);
        tongDai.setTaiXe(xiem);

        // 3. Tiến hành các bước tương tác qua Trung tâm
        System.out.println("--- BUOC 1: KHACH HANG DAT DON ---");
        khach.gui("Don hang: 1 Com tam Suon Bi");

        System.out.println("\n----------------------------------------\n");

        System.out.println("--- BUOC 2: QUAN AN LAM XONG MON ---");
        quan.gui("Xac nhan xong mon");

        System.out.println("\n----------------------------------------\n");

        System.out.println("--- BUOC 3: TAI XE LAY HANG VA GIAO ---");
        xiem.gui("Da nhan hang");
    }
}