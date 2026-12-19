public class Main {
    public static void main(String[] args) {
        System.out.println("=== KIEM THU PROXY PATTERN (LAZY LOADING ANH) ===\n");

        // Khởi tạo danh sách các Proxy ảnh (Rất nhanh, chưa tốn RAM)
        HinhAnh anh1 = new ProxyAnh("hinh_dam_cuoi_4k.jpg");
        HinhAnh anh2 = new ProxyAnh("hinh_du_lich_hd.png");

        System.out.println("1. Da khoi tao xong danh sach 2 anh (Chua co anh nao duoc tai vao RAM).");

        System.out.println("\n2. Nguoi dung bam vao xem Anh 1 lan thu NHA T:");
        anh1.hienThi(); // Lần đầu: Sẽ tải ảnh từ đĩa rồi hiển thị

        System.out.println("\n3. Nguoi dung bam xem lai Anh 1 lan THU HAI:");
        anh1.hienThi(); // Lần 2: Ảnh đã có sẵn trong bộ nhớ, hiển thị ngay không cần tải lại!
    }
}