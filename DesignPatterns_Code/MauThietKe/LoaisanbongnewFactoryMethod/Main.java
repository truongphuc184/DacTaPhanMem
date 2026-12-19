public class Main {
    public static void main(String[] args) {
        System.out.println("=== HE THONG KHOI TAO SAN BONG (FACTORY PATTERN) ===");

        SanBong san1 = SanBongFactory.taoSan("SAN5");
        san1.hienThiThongTin();

        SanBong san2 = SanBongFactory.taoSan("SAN7");
        san2.hienThiThongTin();

        SanBong san3 = SanBongFactory.taoSan("SAN11");
        san3.hienThiThongTin();
    }
}