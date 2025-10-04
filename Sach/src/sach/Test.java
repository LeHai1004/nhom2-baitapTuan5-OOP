/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sach;

/**
 *
 * @author HOANG HAI
 */
public class Test {
       public static void main(String[] args) {
        // Tao doi tuong bang constructor
        Sach sach1 = new Sach("B001", "Lap trinh Java", "Nguyen Van A", 2022, 10);
        Sach sach2 = new Sach("B002", "Cau truc du lieu", "Tran Van B", 2021, 5);

        // Hien thi thong tin
        sach1.hienThiThongTin();
        sach2.hienThiThongTin();

        // Thay doi so luong bang setter
        sach1.setSoLuong(20);
        sach1.hienThiThongTin();

        // Test dong goi: nhap so luong am
        sach2.setSoLuong(-50); // se bi chan
        sach2.hienThiThongTin();
    }
}