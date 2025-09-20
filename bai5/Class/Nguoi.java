package Class;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {
    // thuoc tinh
    private String hoTen140;
    private Date ngaySinh140;
    private String ngheNghiep140;

    // phuong thuc
    // ham khoi tao khong doi so
    public Nguoi() {

    }

    // ham khoi tao co doi so
    public Nguoi(String hoTen140, Date ngaySinh140, String ngheNghiep140) {
        this.hoTen140 = hoTen140;
        this.ngaySinh140 = ngaySinh140;
        this.ngheNghiep140 = ngheNghiep140;
    }

    // nhap cac thong tin tung nguoi trong ho gia dinh
    public void nhapThongTin(Scanner sc) {
        System.out.print("\tNhap ho ten: ");
        hoTen140 = sc.nextLine();
        System.out.print("\tNhap ngay sinh: ");
        String strDate140 = sc.nextLine();
        ngaySinh140 = strToDate(strDate140);
        System.out.print("\tNhap nghe nghiep: ");
        ngheNghiep140 = sc.nextLine();
    }

    // ham thuc hien chuyen string sang date
    private Date strToDate(String strDate140) {
        Date date140 = null;

        SimpleDateFormat sdf140 = new SimpleDateFormat("dd-MM-yyyy");

        try {
            date140 = sdf140.parse(strDate140);
        } catch (ParseException e) {
            System.out.println("Loi dinh dang ngay thang!");
        }

        return date140;
    }

    // hien thi ra tung nguoi
    public void hienThiThongTin() {
        System.out.println("\tHo ten: " + hoTen140);
        System.out.println("\tNgay sinh: " + dateToString(ngaySinh140));
        System.out.println("\tNghe nghiep: " + ngheNghiep140);
    }

    // ham chuyen dinh dang tu date sang String
    private String dateToString(Date date140) {
        SimpleDateFormat sdf140 = new SimpleDateFormat("dd-MM-yyyy");
        return sdf140.format(date140);
    }

    // ham lay thong tin ve ngay sinh
    public Date getNgaySinh() {
        return ngaySinh140;
    }
}
