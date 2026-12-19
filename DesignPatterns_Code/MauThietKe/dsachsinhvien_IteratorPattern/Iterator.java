public interface Iterator {
    boolean hasNext(); // 4. Kiểm tra kết thúc (còn sinh viên chưa duyệt hay không)
    Object next();     // 3. Duyệt và lấy sinh viên tiếp theo
    void reset();      // 5. Đặt lại con trỏ về vị trí ban đầu
}