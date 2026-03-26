package BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_1;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class QuanLySinhVien {
    Scanner sc = new Scanner(System.in);

    private int soLuongSinhVien;
    private SinhVien[] danhSachSinhVien;

    public QuanLySinhVien(int soLuongSinhVien) {
        this.soLuongSinhVien = soLuongSinhVien;
    }

    public void nhapSinhVien(int soLuongSinhVien) {
        String MSSV;
        String hoTen;
        double diemGiaiTich;
        double diemVatLy;
        double diemNhapMonLT;

        for (int i = 0; i < soLuongSinhVien; i++) {
            System.out.println("-- Nhap sinh vien thu " + i + "--");
            System.out.println("Nhap MSSV: ");
            MSSV = sc.nextLine();
            System.out.println("Nhap hoTen: ");
            hoTen = sc.nextLine();
            System.out.println("Nhap diemGiaiTich: ");
            diemGiaiTich = sc.nextDouble();
            System.out.println("Nhap diemVatLy: ");
            diemVatLy = sc.nextDouble();
            System.out.println("Nhap diemNhapMonLT: ");
            diemNhapMonLT = sc.nextDouble();

            danhSachSinhVien[i] = new SinhVien(MSSV, hoTen, diemGiaiTich, diemVatLy, diemNhapMonLT);
        }
    }

    public void nhapDemo() {
        this.soLuongSinhVien = 15;
        danhSachSinhVien = new SinhVien[soLuongSinhVien]; // Khởi tạo mảng 15 phần tử

        danhSachSinhVien[0] = new SinhVien("SV01", "Nguyen Van An", 8.5, 7.0, 9.0);
        danhSachSinhVien[1] = new SinhVien("SV02", "Tran Thi Bich", 4.5, 5.5, 6.0);
        danhSachSinhVien[2] = new SinhVien("SV03", "Le Hoang Nam", 9.0, 9.0, 10.0);
        danhSachSinhVien[3] = new SinhVien("SV04", "Pham Minh Tuan", 6.5, 7.0, 5.5);
        danhSachSinhVien[4] = new SinhVien("SV05", "Vu Hoang Yen", 7.5, 8.0, 8.5);
        danhSachSinhVien[5] = new SinhVien("SV06", "Hoang Quang Anh", 5.0, 4.0, 6.5);
        danhSachSinhVien[6] = new SinhVien("SV07", "Do Bao Ngoc", 8.0, 8.5, 9.0);
        danhSachSinhVien[7] = new SinhVien("SV08", "Bui Tien Dung", 3.5, 4.5, 5.0);
        danhSachSinhVien[8] = new SinhVien("SV09", "Trinh Gia Huy", 7.0, 7.0, 7.0);
        danhSachSinhVien[9] = new SinhVien("SV10", "Ly Phuong Thao", 9.5, 10.0, 9.5);
        danhSachSinhVien[10] = new SinhVien("SV11", "Phan Thanh Binh", 6.0, 5.0, 6.0);
        danhSachSinhVien[11] = new SinhVien("SV12", "Dang Thu Thuy", 8.2, 7.8, 8.4);
        danhSachSinhVien[12] = new SinhVien("SV13", "Ngo Chi Kien", 5.5, 6.5, 4.5);
        danhSachSinhVien[13] = new SinhVien("SV14", "To Ngoc Van", 10.0, 9.5, 10.0);
        danhSachSinhVien[14] = new SinhVien("SV15", "Dinh Cong Thanh", 4.0, 3.5, 5.5);
        
        System.out.println("\n*** Nap du lieu mau thanh cong!");
    }

    public void xuatDanhSachSinhVien() {
        System.out.println("\n* Danh sach tat ca sinh vien");
        SinhVien.printHeader();
        for (int i = 0; i < soLuongSinhVien; i++) {
            System.out.println(danhSachSinhVien[i]);
        }
    }

    public void danhSachNhanHocBong() {
        System.out.println("\n* Danh sach sinh vien duoc nhan hoc bong: ");
        for (int i = 0; i < soLuongSinhVien; i++) {
            if (danhSachSinhVien[i].getDiemTrungBinh() >= 8 && 
                danhSachSinhVien[i].getDiemNhapMonLT() >= 9) {
                System.out.println(danhSachSinhVien[i]);
            }
        }
    }

    public void sinhVienDiemTrungBinhCaoNhat() {
        double diemTrungBinhCaoNhat = 0;
        for (int i = 0; i < soLuongSinhVien; i++) {
            if (danhSachSinhVien[i].getDiemTrungBinh() > diemTrungBinhCaoNhat) {
                diemTrungBinhCaoNhat = danhSachSinhVien[i].getDiemTrungBinh();
            }
        }

        System.out.println("\n* Nhung sinh vien co diem trung binh cao nhat: ");
        for (int i = 0; i < soLuongSinhVien; i++) {
            if (danhSachSinhVien[i].getDiemTrungBinh() == diemTrungBinhCaoNhat) {
                System.out.println(danhSachSinhVien[i]);
            }
        }
    }

    public void inDanhSachTop10SinhVienDiemTrungBinhCaoNhat() {
        SinhVien[] tempDanhSachSinhVien = new SinhVien[soLuongSinhVien];
        System.arraycopy(danhSachSinhVien, 0, tempDanhSachSinhVien, 0, soLuongSinhVien);

        Arrays.sort(tempDanhSachSinhVien, new Comparator<SinhVien>() {
            @Override
            public int compare(SinhVien sv1, SinhVien sv2) {
                return Double.compare(sv2.getDiemTrungBinh(), sv1.getDiemTrungBinh());
            }
        });

        System.out.println("\n* Danh sach top 10 sinh vien diem trung binh cao nhat: ");
        int soHocSinhInRa = soLuongSinhVien > 10 ? 10 : soLuongSinhVien;
        for (int i = 0; i < soHocSinhInRa; i++) {
            System.out.println(tempDanhSachSinhVien[i]);
        }
    }

    public static void main(String[] args) {
        QuanLySinhVien qlsv = new QuanLySinhVien(15);
        qlsv.nhapDemo();

        qlsv.xuatDanhSachSinhVien();
        qlsv.danhSachNhanHocBong();
        qlsv.sinhVienDiemTrungBinhCaoNhat();
        qlsv.inDanhSachTop10SinhVienDiemTrungBinhCaoNhat();

        qlsv.sc.close();
    }
}
