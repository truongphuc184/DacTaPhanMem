public class CauHinhHeThong {
    // Biến tĩnh lưu đối tượng duy nhất
    private static CauHinhHeThong instance;

    private String tenSanBong;
    private double tyLeDatCoc; // Ví dụ: 0.3 = 30%

    // Constructor PRIVATE ngăn bên ngoài dùng từ khóa new
    private CauHinhHeThong() {
        tenSanBong = "San Bong Da Mini Chuyen Nghiep";
        tyLeDatCoc = 0.3; // Mặc định cọc 30%
    }

    // Hàm lấy ra đối tượng duy nhất
    public static CauHinhHeThong getInstance() {
        if (instance == null) {
            instance = new CauHinhHeThong();
        }
        return instance;
    }

    public String getTenSanBong() {
        return tenSanBong;
    }

    public double getTyLeDatCoc() {
        return tyLeDatCoc;
    }

    public void setTyLeDatCoc(double tyLeDatCoc) {
        this.tyLeDatCoc = tyLeDatCoc;
    }
}