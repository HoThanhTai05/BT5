package Testing;

import java.util.Scanner;

import Class.KhuPho;

public class Test {

    public static void main(String[] args) {
        Scanner sc140 = new Scanner(System.in);

        KhuPho qlkp140 = new KhuPho();

        qlkp140.nhapDanhSach(sc140);

        System.out.println("Danh sach ho dan co nguoi 80 tuoi la:");
        qlkp140.timKiemThongTin();

        sc140.close();
    }
}
