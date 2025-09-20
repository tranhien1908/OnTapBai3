package Source;
import java.util.ArrayList;
import java.util.Scanner;

public class QuanLySach {
    private ArrayList<TaiLieu> danhSachTaiLieu;

    public QuanLySach() {
        danhSachTaiLieu = new ArrayList<TaiLieu>(10);
    }

    public void themTaiLieu(TaiLieu taiLieu) {
        danhSachTaiLieu.add(taiLieu);
    }

    public void nhapDanhSachTaiLieu(Scanner sc) {
        String stop;
        do {
            System.out.println("Chon loai tai lieu can them:");
            System.out.println("1. Sach");
            System.out.println("2. Tap Chi");
            System.out.println("3. Bao");
            System.out.print("Lua chon cua ban: ");
            int choice = sc.nextInt();
            sc.nextLine();
            TaiLieu taiLieu = null;
            switch (choice) {
                case 1:
                    taiLieu = new Sach();
                    break;
                case 2:
                    taiLieu = new TapChi();
                    break;
                case 3:
                    taiLieu = new Bao();
                    break;
                default:
                    taiLieu = new Sach();
                    break;
            }
                taiLieu.nhapThongTin(sc);
                themTaiLieu(taiLieu);

                System.out.print("\nBan con muon them tai lieu khong?(c/k):");
                sc.nextLine();
                stop = sc.nextLine();
        } while (stop.equals("c"));
    }

    public void timTaiLieuTheoMa(String maTaiLieu) {
        boolean found = false;
        for (TaiLieu taiLieu : danhSachTaiLieu) {
            if (taiLieu.getMaTaiLieu().equals(maTaiLieu)) {
                taiLieu.hienThiThongTin();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Khong tim thay tai lieu voi ma " + maTaiLieu);
        }
    }

    public void timTaiLieuTheoLoai(String loai) {
        boolean found = false;
        for (TaiLieu taiLieu : danhSachTaiLieu) {
            if (loai.equals("Sach") && (taiLieu instanceof Sach)) {
                taiLieu.hienThiThongTin();
                found = true;
            }else if (loai.equals("TapChi") && (taiLieu instanceof TapChi)) {
                taiLieu.hienThiThongTin();
                found = true;
            }else if (loai.equals("Bao") && (taiLieu instanceof Bao)) {
                taiLieu.hienThiThongTin();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Khong tim thay tai lieu loai " + loai);
        }
    }
}