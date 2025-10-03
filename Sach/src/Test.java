/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quanlysach;

/**
 *
 * @author Cao Phạm Nhật Quang
 */
public class Test {
    public static void main(String[] arg){
            Sach s1 = new Sach("B0001","Thực hành lập trình hướng đối tượng","Nguyễn Văn Anh",2000,1);
            s1.hienThiThongTin();
            
            Sach s2 = new Sach();
            s2.setmaSach("B0002");
            s2.settieuDe("Lập trình hướng đối tượng");
            s2.settacGia("Trần Minh Đức");
            s2.setnamXuatBan(2020);
            s2.setsoLuong(5);
            
            System.out.println("Mã sách:" + s2.getmaSach());
            System.out.println("Tiêu đề: " + s2.gettieuDe());
            System.out.println("Tác giả: " + s2.gettacGia());
            System.out.println("Năm xuất bản: " + s2.getnamXuatBan());
            System.out.println("Số lượng: " + s2.getsoLuong());
    }
}
