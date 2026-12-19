public class ProxyAnh implements HinhAnh {
    private AnhThuc anhThuc;
    private String tenFile;

    public ProxyAnh(String tenFile) {
        this.tenFile = tenFile;
        // Chu y: Chưa khoi tao AnhThuc o day de tiet kiem bo nho!
    }

    @Override
    public void hienThi() {
        // Chỉ tải ảnh thật ở lần đầu tiên người dùng bấm xem
        if (anhThuc == null) {
            anhThuc = new AnhThuc(tenFile);
        }
        anhThuc.hienThi();
    }
}