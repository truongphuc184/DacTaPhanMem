import java.util.Stack;

public class BieuThucParser {

    // Phương thức đọc chuỗi dạng Hậu tố (Postfix) và tự động nối thành cây Composite
    public static BieuThuc taoCayTuPostfix(String chuoiBieuThuc) {
        Stack<BieuThuc> stack = new Stack<>();
        String[] cacPhanTu = chuoiBieuThuc.split("\\s+");

        for (String pt : cacPhanTu) {
            if (pt.isEmpty()) continue;

            // Nếu là phép toán -> Tạo nút Composite
            if (isToanTu(pt)) {
                BieuThuc phai = stack.pop();
                BieuThuc trai = stack.pop();
                BieuThuc nodePhepToan = taoNodePhepToan(pt, trai, phai);
                stack.push(nodePhepToan);
            } else {
                // Nếu là số -> Tạo nút Leaf
                double giaTri = Double.parseDouble(pt);
                stack.push(new So(giaTri));
            }
        }

        // Trả về gốc của cây biểu thức
        return stack.pop();
    }

    private static boolean isToanTu(String s) {
        return s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/");
    }

    private static BieuThuc taoNodePhepToan(String toanTu, BieuThuc trai, BieuThuc phai) {
        switch (toanTu) {
            case "+": return new PhepCong(trai, phai);
            case "-": return new PhepTru(trai, phai);
            case "*": return new PhepNhan(trai, phai);
            case "/": return new PhepChia(trai, phai);
            default: throw new IllegalArgumentException("Toan tu khong hop le: " + toanTu);
        }
    }
}