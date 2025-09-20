package Source;
import java.util.Scanner;

public class Sach extends TaiLieu {
    private String tacGia;
    private int soTrang;

    public Sach() {
    }

    public Sach(String maTaiLieu, String tenNhaXuatBan, int soBanPhatHanh, String tacGia, int soTrang) {
        super(maTaiLieu, tenNhaXuatBan, soBanPhatHanh);
        this.tacGia = tacGia;
        this.soTrang = soTrang;
    }

    public void nhapThongTin(Scanner sc) {
        super.nhapThongTin(sc);
        sc.nextLine();
        System.out.print("Nhap ten tac gia: ");
        tacGia = sc.nextLine();
        System.out.print("Nhap so trang: ");
        soTrang = sc.nextInt();
    }

    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Ten tac gia: " + tacGia);
        System.out.println("So trang: " + soTrang);
    }
}
