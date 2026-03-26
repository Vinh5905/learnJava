package BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_2;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("_____________________________________________________________________________________________________________________");
        System.out.println("_______________________________________________________ BAI 1 _______________________________________________________");
        System.out.println("_____________________________________________________________________________________________________________________\n");

        System.out.println("Nhap toa do diem A (x y): ");
        ToaDo a = new ToaDo(sc.nextDouble(), sc.nextDouble());

        System.out.println("Nhap toa do diem B (x y): ");
        ToaDo b = new ToaDo(sc.nextDouble(), sc.nextDouble());

        double khoangCach = ToaDo.khoangCach2ToaDo(a, b);
        System.out.println("\nKhoang cach AB la: " + khoangCach + "\n");



        System.out.println("_____________________________________________________________________________________________________________________");
        System.out.println("_______________________________________________________ BAI 2 _______________________________________________________");
        System.out.println("_____________________________________________________________________________________________________________________\n");
        // 1. Hình Tam Giác
        ToaDo[] pointsTG = {new ToaDo(0,0), new ToaDo(3,0), new ToaDo(0,4)};
        DaGiac h1 = new TamGiac(pointsTG);

        // 2. Hình Chữ Nhật
        ToaDo[] pointsHCN = {new ToaDo(0,0), new ToaDo(5,0), new ToaDo(5,3), new ToaDo(0,3)};
        DaGiac h2 = new HinhChuNhat(pointsHCN);

        // 3. Hình Vuông
        ToaDo[] pointsHV = {new ToaDo(1,1), new ToaDo(5,1), new ToaDo(5,5), new ToaDo(1,5)};
        DaGiac h3 = new HinhVuong(pointsHV);

        // 4. Hình Bình Hành
        ToaDo[] pointsHBH = {new ToaDo(0,0), new ToaDo(4,0), new ToaDo(5,3), new ToaDo(1,3)};
        DaGiac h4 = new HinhBinhHanh(pointsHBH);

        // 5. Tứ Giác
        ToaDo[] pointsTuGiac = {new ToaDo(0,0), new ToaDo(5,1), new ToaDo(4,6), new ToaDo(1,5)};
        DaGiac h5 = new TuGiac(pointsTuGiac);


        System.out.println("\nTAT CA HAM DEU ANH HUONG DEN KET QUA SAU MOI LAN GOI !\n");
        DaGiac[] danhSachHinh = {h1, h2, h3, h4, h5};
        for (DaGiac hinh : danhSachHinh) {
            String tenHinh = hinh.getClass().getSimpleName();
            System.out.println("\n--------------------------- ĐANG XỬ LÝ: " + tenHinh + " ---------------------------");

            System.out.println("\n* Toa do goc cua hinh : ");
            DaGiac.xuat(hinh); 

            // Tinh toan
            System.out.printf("\n- Chu vi: %.2f\n", hinh.tinhChuVi());         
            System.out.printf("- Diện tích: %.2f\n", hinh.tinhDienTich());

            // Hanh dong
            hinh.tinhTien(2, 5);
            DaGiac.xuat(hinh);

            hinh.thuPhong(2);
            DaGiac.xuat(hinh);

            hinh.quay(45);
            DaGiac.xuat(hinh);

        }

        sc.close();
    }
}
