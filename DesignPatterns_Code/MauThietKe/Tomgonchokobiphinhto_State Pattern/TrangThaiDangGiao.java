public class TrangThaiDangGiao implements TrangThaiDonHang {
    @Override
    public void huyDon(DonHangShopee donHang) {
        System.out.println("-> [Loi]: Quan da nau va Tai xe dang giao, KHONG THE huy don!");
    }

    @Override
    public void giaoHang(DonHangShopee donHang) {
        System.out.println("-> [Loi]: Tai xe DANG GIAO HANG roi, khong can thao tac lai!");
    }

    @Override
    public void hoanThanh(DonHangShopee donHang) {
        System.out.println("-> [ShopeeFood]: Khach hang da nhan mon! Don hang HOAN THANH.");
        // Chuyển sang trạng thái Hoàn thành
        donHang.setTrangThai(new TrangThaiHoanThanh());
    }
}