public class SanBongFactory {
    public static SanBong taoSan(String loaiSan) {
        if (loaiSan.equalsIgnoreCase("SAN5")) {
            return new San5();
        } else if (loaiSan.equalsIgnoreCase("SAN7")) {
            return new San7();
        } else if (loaiSan.equalsIgnoreCase("SAN11")) {
            return new San11();
        }
        return null;
    }
}