package sach;

public class Test {
    public static void main(String[] args) {
        // Tao doi tuong bang constructor day du
        Sach s1 = new Sach("B001", "Lap trinh Java", "Nguyen Van A", 2021, 10);

        // Tao doi tuong bang constructor mac dinh + setter
        Sach s2 = new Sach();
        s2.setMaSach("B002");
        s2.setTieuDe("Cau truc du lieu");
        s2.setTacGia("Tran Thi B");
        s2.setNamXuatBan(2020);
        s2.setSoLuong(5);

        // Hien thi thong tin
        System.out.println("Thong tin sach 1:");
        s1.hienThiThongTin();

        System.out.println("Thong tin sach 2:");
        s2.hienThiThongTin();
    }
}


