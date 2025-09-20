package Source;
import java.util.Scanner;

public class TaiLieu {
    private String maTaiLieu;
    private String tenNXB;
    private int soBanPhatHanh;

    public TaiLieu() {
    }

    public TaiLieu(String maTaiLieu, String tenNXB, int soBanPhatHanh) {
        this.maTaiLieu = maTaiLieu;
        this.tenNXB = tenNXB;
        this.soBanPhatHanh = soBanPhatHanh;
    }

    public void nhapThongTin(Scanner sc) {
        System.out.print("Nhap ma tai lieu: ");
        maTaiLieu = sc.nextLine();
        System.out.print("Nhap ten NXB: ");
        tenNXB = sc.nextLine();
        System.out.print("Nhap so ban phat hanh: ");
        soBanPhatHanh = sc.nextInt();
    }

    public void hienThiThongTin() {
        System.out.println("Ma tai lieu: " + maTaiLieu);
        System.out.println("Ten NXB: " + tenNXB);
        System.out.println("So ban phat hanh: " + soBanPhatHanh);
    }

    public String getMaTaiLieu() {
        return maTaiLieu;
    }

}
