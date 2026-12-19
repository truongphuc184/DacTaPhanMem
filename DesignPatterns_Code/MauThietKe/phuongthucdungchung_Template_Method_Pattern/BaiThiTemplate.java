public abstract class BaiThiTemplate {
    
    // Phương thức khuôn mẫu (Template Method) định nghĩa các bước cố định
    public final void lamBaiThi() {
        dangNhap();
        lamCauHoi(); // Bước riêng từng môn tự cài đặt
        nopBaiVaChamDiem();
    }

    // Bước chung 1
    private void dangNhap() {
        System.out.println("1. Hoc sinh dang nhap va xac thuc thong tin.");
    }

    // Bước riêng: Các lớp con bắt buộc phải cài đặt nội dung câu hỏi
    protected abstract void lamCauHoi();

    // Bước chung 2
    private void nopBaiVaChamDiem() {
        System.out.println("3. He thong luu bai lam, tu dong cham diem va hien thi ket qua.\n");
    }
}