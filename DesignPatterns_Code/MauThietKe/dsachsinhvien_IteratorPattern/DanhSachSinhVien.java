import java.util.ArrayList;
import java.util.List;

public class DanhSachSinhVien {
    private List<SinhVien> dsSinhVien;

    public DanhSachSinhVien() {
        dsSinhVien = new ArrayList<>();
    }

    // 1. Thêm sinh viên vào danh sách
    public void themSinhVien(SinhVien sv) {
        dsSinhVien.add(sv);
        System.out.println("-> Da them sinh vien: " + sv.toString());
    }

    // Phương thức tạo Iterator
    public Iterator getIterator() {
        return new SinhVienIterator();
    }

    // Inner Class cài đặt Iterator riêng cho danh sách sinh viên
    private class SinhVienIterator implements Iterator {
        private int index = 0;

        @Override
        public boolean hasNext() {
            return index < dsSinhVien.size();
        }

        @Override
        public Object next() {
            if (this.hasNext()) {
                return dsSinhVien.get(index++);
            }
            return null;
        }

        @Override
        public void reset() {
            index = 0; // Đưa vị trí duyệt về sinh viên đầu tiên
        }
    }
}