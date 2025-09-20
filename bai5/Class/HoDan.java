package Class;

import java.util.Date;
import java.util.Scanner;

public class HoDan extends Nguoi {
    // thuoc tinh
    private int soNguoi140;
    private int soNha140;
    private Nguoi[] list140; // list la mang danh sach chua cac thanh vien trong ho

    // phuong thuc
    // ham khoi tao khong doi so
    public HoDan() {
        list140 = new Nguoi[10];
    }

    // ham khoi tao co doi so
    public HoDan(String hoTen, Date ngaySinh, String ngheNghiep, int soNguoi140, int soNha140) {
        super(hoTen, ngaySinh, ngheNghiep);
        this.soNguoi140 = soNguoi140;
        this.soNha140 = soNha140;
        list140 = new Nguoi[10]; // khởi tạo mảng
    }

    // ham nhap
    public void nhapThongTin(Scanner sc) {
        System.out.print("\tNhap so nguoi: ");
        soNguoi140 = sc.nextInt();
        sc.nextLine();
        System.out.print("\tNhap so nha: ");
        soNha140 = sc.nextInt();
        sc.nextLine();
        System.out.println("\tNhap thong tin cho tung nguoi trong ho:");
        for (int i = 0; i < soNguoi140; i++) {
            System.out.println("Nguoi thu " + (i + 1) + " la:");
            list140[i] = new Nguoi();
            list140[i].nhapThongTin(sc);
        }
    }

    // hien thi
    public void hienThiThongTin() {
        System.out.println("\tSo nguoi: " + soNguoi140);
        System.out.println("\tSo nha: " + soNha140);
        System.out.println("\tThong tin cua tung nguoi trong gia dinh:");
        for (int i = 0; i < soNguoi140; i++) {
            System.out.println("Nguoi thu " + (i + 1) + " la:");
            list140[i].hienThiThongTin();
        }
    }

    // ham lay ra thanh vien trong ho dan
    public Nguoi[] getList() {
        return list140;
    }

    // ham lay ra so thanh vien trong ho gia dinh
    public int getSoNguoi() {
        return soNguoi140;
    }
}
