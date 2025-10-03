package Sach;

public class Test {
    public static void main(String[] args) {
        // Tạo đối tượng bằng constructor đầy đủ
        Sach sach1 = new Sach("B001", "Lập Trình Java OOP", "Nguyễn Văn A", 2021, 10);

        // Tạo đối tượng bằng constructor rỗng rồi set từng giá trị
        Sach sach2 = new Sach();
        sach2.setMaSach("B002");
        sach2.setTieuDe("Lập Trình OOP");
        sach2.setTacGia("Trần Thị B");
        sach2.setNamXuatBan(2020);
        sach2.setSoLuong(5);

        // Hiển thị thông tin
        sach1.hienThiThongTin();
        sach2.hienThiThongTin();
    }
}
