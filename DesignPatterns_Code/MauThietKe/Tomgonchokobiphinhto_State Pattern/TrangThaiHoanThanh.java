public class TrangThaiHoanThanh implements TrangThaiDonHang {
    @Override
    public void huyDon(DonHangShopee donHang) {
        System.out.println("-> [Loi]: Don hang da hoan thanh, KHONG THE huy!");
    }

    @Override
    public void giaoHang(DonHangShopee donHang) {
        System.out.println("-> [Loi]: Don hang da giao xong tu truoc!");
    }

    @Override
    public void hoanThanh(DonHangShopee donHang) {
        System.out.println("-> [Loi]: Don hang nay DA HOAN THANH roi!");
    }
}