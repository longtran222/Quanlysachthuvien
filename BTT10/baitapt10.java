package BTT10;

import java.util.ArrayList;
import java.util.Scanner;

public class baitapt10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<sach> dsSach = new ArrayList<>();

        System.out.print("Nhap so luong sach giao khoa: ");
        int nSGK = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < nSGK; i++) {
            sach sgk = new sachgiaokhoa();
            sgk.nhap(sc);
            dsSach.add(sgk);
        }

        System.out.print("Nhap so luong sach tham khao: ");
        int nSTK = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < nSTK; i++) {
            sach stk = new sachthamkhao();
            stk.nhap(sc);
            dsSach.add(stk);
        }

        for (sach s : dsSach) {
            s.inthongtinsach();
        }

        System.out.println("Tong thanh tien tat ca sach trong thu vien: " + sach.tinhTongTienThuVien(dsSach));

        sc.close();
    }
}
