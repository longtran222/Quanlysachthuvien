package BTT10;

import java.util.Scanner;

public class sachthamkhao extends sach {
    public double thue;

    public sachthamkhao() {
        super();
    }

    public sachthamkhao(String masach, String ngaynhap, double dongia, int sl, String nhaxuatban, double thue) {
        super(masach, ngaynhap, dongia, sl, nhaxuatban);
        this.thue = thue;
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Thue: ");
        thue = Double.parseDouble(sc.nextLine());
    }

    @Override
    public double tinhThanhTien() {
        return sl * dongia + thue;
    }

    @Override
    public void inthongtinsach() {
        super.inthongtinsach();
        System.out.println("Thue: " + thue + "| Thanh tien: " + tinhThanhTien());
    }
}
