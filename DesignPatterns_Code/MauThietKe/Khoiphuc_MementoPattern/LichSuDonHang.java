import java.util.Stack;

public class LichSuDonHang {
    private Stack<DonHangMemento> dsLichSu = new Stack<>();

    public void luuSnapshot(DonHangMemento memento) {
        dsLichSu.push(memento);
    }

    public DonHangMemento undo() {
        if (!dsLichSu.isEmpty()) {
            return dsLichSu.pop();
        }
        return null;
    }
}