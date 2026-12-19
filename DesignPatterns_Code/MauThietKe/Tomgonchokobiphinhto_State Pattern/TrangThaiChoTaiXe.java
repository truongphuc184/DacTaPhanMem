public class TrangThaiChoTaiXe implements TrangThaiDonHang {
    @Override
    public void huyDon(DonHangShopee donHang) {
        System.out.println("-> [ShopeeFood]: Da HUY don hang thanh cong (Chua co tai xe nhan).");
    }

    @Override
    public void giaoHang(DonHangShopee donHang) {
        System.out.println("-> [ShopeeFood]: Tai xe da nhan don va dang den quan lay mon!");
        // Chuyển sang trạng thái Đang giao
        donHang.setTrangThai(new TrangThaiDangGiao());
    }

    @Override
    public void hoanThanh(DonHangShopee donHang) {
        System.out.println("-> [Loi]: Don hang chua duoc giao, KHONG THE hoan thanh!");
    }
}