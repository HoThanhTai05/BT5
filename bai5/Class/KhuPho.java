package Class;

import java.util.ArrayList;
import java.util.Date;
import java.util.InputMismatchException;
import java.util.Scanner;

public class KhuPho {
    private ArrayList<HoDan> danhSachHoDan;

    public KhuPho() {
        danhSachHoDan = new ArrayList<>();
    }

    public void themHoDan(HoDan hoDan) {
        danhSachHoDan.add(hoDan);
    }

    public void nhapDanhSach(Scanner scanner) {
        HoDan hoDan;
        
        System.out.print("Nhập vào số hộ dân: ");
        int soHoDan;
        do {
            try {
                soHoDan = scanner.nextInt();
                if (soHoDan <= 0) {
                    System.out.print("Số hộ dân phải lớn hơn 0. Nhập lại: ");
                } else {
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.print("Vui lòng nhập số nguyên. Nhập lại: ");
                scanner.nextLine();
            }
        } while (true);
        
        scanner.nextLine();
        System.out.println("Nhập vào thông tin cho từng hộ dân:");
        
        for (int i = 0; i < soHoDan; i++) {
            System.out.println("Hộ dân thứ " + (i + 1) + ":");
            hoDan = new HoDan();
            hoDan.nhapThongTin(scanner);
            themHoDan(hoDan);
            System.out.println("---");
        }
    }

    public void hienThiDanhSach() {
        if (danhSachHoDan.isEmpty()) {
            System.out.println("Danh sách hộ dân trống!");
            return;
        }
        
        int soHoDan = danhSachHoDan.size();
        for (int i = 0; i < soHoDan; i++) {
            System.out.println("Hộ dân thứ " + (i + 1) + ":");
            danhSachHoDan.get(i).hienThiThongTin();
            System.out.println("---");
        }
    }

    public void timKiemThongTin() {
        Date now = new Date();
        int namHienTai = now.getYear() + 1900;
        
        if (danhSachHoDan == null || danhSachHoDan.isEmpty()) {
            System.out.println("Danh sách hộ dân trống!");
            return;
        }
        
        boolean found = false;
        System.out.println("=== NGƯỜI 80 TUỔI ===");
        
        for (HoDan hoDan : danhSachHoDan) {
            Nguoi[] danhSachThanhVien = hoDan.getList();
            if (danhSachThanhVien == null || hoDan.getSoNguoi() == 0) {
                continue;
            }
            
            for (int i = 0; i < hoDan.getSoNguoi(); i++) {
                if (danhSachThanhVien[i] != null) {
                    Date ngaySinh = danhSachThanhVien[i].getNgaySinh();
                    if (ngaySinh != null) {
                        int tuoi = namHienTai - (ngaySinh.getYear() + 1900);
                        if (tuoi == 80) {
                            System.out.println("Tìm thấy người 80 tuổi trong hộ:");
                            hoDan.hienThiThongTin();
                            found = true;
                            break; // Only show each household once
                        }
                    }
                }
            }
        }
        
        if (!found) {
            System.out.println("Không tìm thấy người 80 tuổi nào trong khu phố!");
        }
    }
    
    // Getter methods
    public ArrayList<HoDan> getDanhSachHoDan() {
        return danhSachHoDan;
    }
    
    public int getSoHoDan() {
        return danhSachHoDan.size();
    }
}