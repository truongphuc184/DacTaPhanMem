public class Main {
    public static void main(String[] args) {
        System.out.println("=== KIEM THU TEMPLATE METHOD PATTERN ===\n");

        System.out.println("--- BAT DAU BAI THI MON TOAN ---");
        BaiThiTemplate thiToan = new BaiThiToan();
        thiToan.lamBaiThi();

        System.out.println("--- BAT DAU BAI THI MON TIENG ANH ---");
        BaiThiTemplate thiTiengAnh = new BaiThiTiengAnh();
        thiTiengAnh.lamBaiThi();
    }
}