public class Main {
    public static void main(String[] args) {
        System.out.println("=== KIEM THU COMMAND PATTERN ===");

        // 1. Tạo các thiết bị thực tế (Receivers)
        Den denPhongKhach = new Den();
        Quat quatTran = new Quat();

        // 2. Tạo các đối tượng Lệnh (Commands)
        Command lenhBatDen = new LenhBatDen(denPhongKhach);
        Command lenhBatQuat = new LenhBatQuat(quatTran);

        // 3. Tạo chiếc Remote điều khiển (Invoker)
        RemoteDieuKhien remote = new RemoteDieuKhien();

        // Bấm nút bật Đèn
        System.out.println("\nNguoi dung gán lenh Bat Den va nhan nut:");
        remote.setCommand(lenhBatDen);
        remote.meNut();

        // Bấm nút bật Quạt
        System.out.println("\nNguoi dung chuyen sang lenh Bat Quat va nhan nut:");
        remote.setCommand(lenhBatQuat);
        remote.meNut();
    }
}