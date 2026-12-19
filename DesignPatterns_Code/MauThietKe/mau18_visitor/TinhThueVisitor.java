public class TinhThueVisitor implements KhachTham {
    @Override
    public void thamMonAn(MonAn monAn) {
        double thue = monAn.getGia() * 0.05; // Món ăn chịu 5% thuế
        System.out.println("Mon an '" + monAn.getTen() + "' | Gia: " + (long)monAn.getGia() + " VND -> Thue (5%): " + (long)thue + " VND");
    }

    @Override
    public void thamDoUong(DoUong doUong) {
        double thue = doUong.getGia() * 0.10; // Đồ uống chịu 10% thuế tiêu thụ
        System.out.println("Do uong '" + doUong.getTen() + "' | Gia: " + (long)doUong.getGia() + " VND -> Thue (10%): " + (long)thue + " VND");
    }
}