public class Main {
    public static void main(String[] args) {
        System.out.println("=== KIEM THU COMPOSITE PATTERN (BIEU THUC TOAN HOC) ===\n");

        // -------------------------------------------------------------
        // CÁCH 1: Tự dựng cây thủ công bằng tay: (5 + 10) * 2
        // -------------------------------------------------------------
        System.out.println("--- CACH 1: DUNG CAY THU CONG BAN TAY ---");
        BieuThuc so5 = new So(5);
        BieuThuc so10 = new So(10);
        BieuThuc so2 = new So(2);

        BieuThuc phepCong = new PhepCong(so5, so10); // (5 + 10)
        BieuThuc bieuThucThuCong = new PhepNhan(phepCong, so2); // (5 + 10) * 2

        System.out.println("Bieu thuc: (5 + 10) * 2");
        System.out.println("-> Ket qua tinh duoc: " + bieuThucThuCong.tinhGiaTri());

        System.out.println("\n----------------------------------------\n");

        // -------------------------------------------------------------
        // CÁCH 2: Tự động dựng cây từ chuỗi văn bản (Parser)
        // -------------------------------------------------------------
        System.out.println("--- CACH 2: TU DONG DUNG CAY TU CHUOI PHAN TICH ---");

        // Chuỗi "20 10 + 5 /" tương ứng biểu thức: (20 + 10) / 5
        String chuoi1 = "20 10 + 5 /";
        System.out.println("Chuoi dau vao 1: " + chuoi1 + "  <=>  (20 + 10) / 5");
        BieuThuc cay1 = BieuThucParser.taoCayTuPostfix(chuoi1);
        System.out.println("-> Ket qua: " + cay1.tinhGiaTri());

        System.out.println();

        // Chuỗi "10 5 * 6 2 / -" tương ứng biểu thức: (10 * 5) - (6 / 2)
        String chuoi2 = "10 5 * 6 2 / -";
        System.out.println("Chuoi dau vao 2: " + chuoi2 + "  <=>  (10 * 5) - (6 / 2)");
        BieuThuc cay2 = BieuThucParser.taoCayTuPostfix(chuoi2);
        System.out.println("-> Ket qua: " + cay2.tinhGiaTri());
    }
}