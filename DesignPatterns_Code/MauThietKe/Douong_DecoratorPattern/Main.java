public class Main {
    public static void main(String[] args) {
        System.out.println("=== KIEM THU DECORATOR PATTERN (QUAN CA PHE) ===\n");

        // Ly 1: Cà phê đen + Sữa (20k + 5k = 25k)
        System.out.println("--- KHACH HANG 1 ---");
        DoUong ly1 = new CaPheDen();
        ly1 = new ThemSua(ly1);

        System.out.println("Mon da chon: " + ly1.getMoTa());
        System.out.println("-> Tong tien: " + (long)ly1.tinhGia() + " VND");

        System.out.println("\n----------------------------------------\n");

        // Ly 2: Cà phê đen + Sữa + Trân châu + Kem (20k + 5k + 7k + 10k = 42k)
        System.out.println("--- KHACH HANG 2 ---");
        DoUong ly2 = new CaPheDen();
        ly2 = new ThemSua(ly2);
        ly2 = new ThemTranChau(ly2);
        ly2 = new ThemKem(ly2);

        System.out.println("Mon da chon: " + ly2.getMoTa());
        System.out.println("-> Tong tien: " + (long)ly2.tinhGia() + " VND");
    }
}