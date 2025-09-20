package Testing;

import java.util.Scanner;
import Source.QuanLySach;

public class test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        QuanLySach qls = new QuanLySach();

        qls.nhapDanhSachTaiLieu(sc);

        System.out.print("\nNhap loai tai lieu can tim:");
        String loaiCanTim = sc.nextLine();
        qls.timTaiLieuTheoLoai(loaiCanTim);

        System.out.print("\nNhap ma tai lieu can tim:");
        String maCanTim = sc.nextLine();
        qls.timTaiLieuTheoMa(maCanTim);
    }
    //Mã sinh viên: 2311505312312
}
