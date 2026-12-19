public class RemoteDieuKhien {
    private Command nutBam;

    // Gán lệnh cho nút bấm trên Remote
    public void setCommand(Command command) {
        this.nutBam = command;
    }

    // Khi người dùng nhấn nút trên Remote
    public void meNut() {
        if (nutBam != null) {
            nutBam.execute();
        }
    }
}