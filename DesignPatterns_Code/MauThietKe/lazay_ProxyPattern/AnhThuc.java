public class AnhThuc implements HinhAnh {
    private String tenFile;

    public AnhThuc(String tenFile) {
        this.tenFile = tenFile;
        taiAnhTuDia(); // Mô phỏng hành động tốn thời gian
    }

    private void taiAnhTuDia() {
        System.out.println("-> [He thong]: Dang tai anh dung luong cao '" + tenFile + "' tu o đia... (Tiem ton dung luong & RAM)");
    }

    @Override
    public void hienThi() {
        System.out.println("-> [Hien thi]: Anh '" + tenFile + "' dang duoc chieu tren man hinh.");
    }
}