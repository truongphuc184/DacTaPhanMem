import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== KIEM THU VISITOR PATTERN (TINH THUE SAN PHAM) ===\n");

        // 1. Tạo danh sách các sản phẩm trong đơn hàng
        List<SanPham> donHang = new ArrayList<>();
        donHang.add(new MonAn("Com tam Suon Bi", 45000));
        donHang.add(new DoUong("Tra sua Tran chau", 30000));

        // 2. Tạo đối tượng khách thăm tính thuế
        KhachTham tinhThueVisitor = new TinhThueVisitor();

        // 3. Duyệt qua từng sản phẩm và đón khách thăm vào tính toán
        System.out.println("--- KET QUA TINH THUE QUA VISITOR ---");
        for (SanPham sp : donHang) {
            sp.accept(tinhThueVisitor);
        }
    }
}