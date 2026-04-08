package views;

import java.util.ArrayList;
import java.util.Scanner;
import model.HocSinh1;
import repository.HocSinhRepository;

/**
 *
 * @author Ánh Baby
 */
public class QLSV {

    static HocSinhRepository repo = new HocSinhRepository();
    static Scanner sc = new Scanner(System.in);

    public static void inDanhSach() {
        ArrayList<HocSinh1> list = repo.getAll();

        System.out.println("DSHS là: ");
        for (HocSinh1 hs : list) {
            System.out.println(hs);

        }
    }

    public static void suaHS() {
        System.out.println("Mời nhập thông tin HS: ");
        System.out.println("Mời mahs: ");
        String maHS = sc.nextLine();
        System.out.println("Mời tenhs: ");
        String tenHS = sc.nextLine();
        System.out.println("Mời nganh: ");
        String nganh = sc.nextLine();
        System.out.println("Mời gioitinh: ");
        String gt = sc.nextLine();
        boolean gioiTinh = gt.equalsIgnoreCase("Nam") ? true : false;

        System.out.println("Mời nhập điểm trung bình: ");
        double diemTB = Double.parseDouble(sc.nextLine());
        
        
        HocSinh1 hs = new HocSinh1(maHS, tenHS, nganh, gioiTinh, diemTB);
        
        int row = repo.updateHocSinh(hs);
        
        if (row > 0) {
            System.out.println("sửa thành công hs:" + hs);
            inDanhSach();
        } else {
            System.out.println("không sửa được dòng nào: ");
        }
    }

    public static void timTheoMa() {
        System.out.println("Mời bạn nhập masv cần tìm: ");
        String ma = sc.nextLine();// ép kiểu cho đúng là được

        HocSinh1 hs = repo.findByMaSV(ma);
        if (hs != null) {
            System.out.println("Đã tìm thấy hs :" + hs);
        } else {
            System.out.println("Không tìm thấy có mã: " + ma);
        }
    }

    public static void main(String[] args) {
        int chon = 0;
        while (true) {
            System.out.println("----------------------------");
            System.out.println("1. Load toàn bộ sinh viên");
            System.out.println("2. Tìm HS");
            System.out.println("3. Sửa HS");
//            System.out.println("4. Xóa HS");
            System.out.println("0. Thoát");
            System.out.println("-----------------------------");
            System.out.println("Mời bạn chọn 1 mục:");
            chon = Integer.parseInt(sc.nextLine());
            switch (chon) {
                case 1:
                    System.out.println("1. Load toàn bộ sinh viên");
                    inDanhSach();
                    break;
                case 2:
                    System.out.println("2. Tìm HS");
                    timTheoMa();
                    break;
                case 3:
                    System.out.println("3. Sửa HS");
                    suaHS();
                    break;
                case 0:
                    System.out.println("0. Thoát");
                    break;
                default:
                    System.out.println("Mời bạn chọn 1 mục:");
            }
        }

    }

}
