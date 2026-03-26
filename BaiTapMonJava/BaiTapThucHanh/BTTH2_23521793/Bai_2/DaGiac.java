package BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_2;
import java.util.Scanner;

public abstract class DaGiac {
    protected int soDinh;
    protected ToaDo[] dsToaDo;

    public DaGiac(int soDinh) {
        this.soDinh = soDinh;
        this.dsToaDo = new ToaDo[soDinh];
    }

    public DaGiac(int soDinh, ToaDo[] dsToaDo) {
        this.soDinh = soDinh;
        this.dsToaDo = dsToaDo;
    }

    public void nhap(Scanner sc) {
        int x;
        int y;

        System.out.println("\n* Nhap cac dinh: ");
        for (int i = 0; i < soDinh; i++) {
            System.out.println("Dinh " + (i + 1) + " - x : ");
            x = sc.nextInt();
            System.out.println("Dinh " + (i + 1) + " - y : ");
            y = sc.nextInt();

            dsToaDo[i] = new ToaDo(x, y);
        }
    }

    public static void xuat(DaGiac hinhDaGiac) {
        for (int i = 0; i < hinhDaGiac.soDinh; i++) {
            System.out.println("Dinh " + (i + 1) + ": " + "(" + hinhDaGiac.dsToaDo[i].getX() + ", " + hinhDaGiac.dsToaDo[i].getY() + ")");
        }
    }

    public void tinhTien(double khoangCachX, double khoangCachY) {
        System.out.println("\n* Tinh tien hinh theo vector (" + khoangCachX + ", " + khoangCachY + ") : ");

        for (int i = 0; i < soDinh; i++) {
            double toaDoX_Moi = dsToaDo[i].getX() + khoangCachX;
            double toaDoY_Moi = dsToaDo[i].getY() + khoangCachY;

            dsToaDo[i].setX(toaDoX_Moi);
            dsToaDo[i].setY(toaDoY_Moi);
        }
    }

    public ToaDo tinhTrongTam() {
        double trongTamX = 0;
        double trongTamY = 0;
        for (int i = 0; i < soDinh; i++) {
            trongTamX += dsToaDo[i].getX();
            trongTamY += dsToaDo[i].getY();
        }
        trongTamX = trongTamX / soDinh;
        trongTamY = trongTamY / soDinh;

        return new ToaDo(trongTamX, trongTamY);
    }


    public void thuPhong(double heSoTiLe) {
        System.out.println("\n* Thu nho / Phong to hinh anh len x" + heSoTiLe + " : ");

        ToaDo toaDoTrongTam = tinhTrongTam();
        for (int i = 0; i < soDinh; i++) {
            double khoangCachX = dsToaDo[i].getX() - toaDoTrongTam.getX();
            double khoangCachY = dsToaDo[i].getY() - toaDoTrongTam.getY();

            double toaDoX_Moi = toaDoTrongTam.getX() + (khoangCachX * heSoTiLe);
            double toaDoY_Moi = toaDoTrongTam.getY() + (khoangCachY * heSoTiLe);

            dsToaDo[i].setX(toaDoX_Moi);
            dsToaDo[i].setY(toaDoY_Moi);
        }
    }


    public void quay(double gocXoayDo) {
        System.out.println("\n* Xoay hinh " + gocXoayDo + "° : ");

        ToaDo toaDoTrongTam = tinhTrongTam();

        double radian = Math.toRadians(gocXoayDo);
        double cosA = Math.cos(radian);
        double sinA = Math.sin(radian);

        for (int i = 0; i < soDinh; i++) {
            double khoangCachX = dsToaDo[i].getX() - toaDoTrongTam.getX();
            double khoangCachY = dsToaDo[i].getY() - toaDoTrongTam.getY();

            double toaDoX_Moi = toaDoTrongTam.getX() + (khoangCachX * cosA - khoangCachY * sinA);
            double toaDoY_Moi = toaDoTrongTam.getY() + (khoangCachX * sinA + khoangCachY * cosA);

            dsToaDo[i].setX(toaDoX_Moi);
            dsToaDo[i].setY(toaDoY_Moi);
        }
    }

    public double tinhChuVi() {
        double tongChuVi = 0;
        
        for (int i = 0; i < soDinh; i++) {
            ToaDo diemHienTai = dsToaDo[i];
            
            ToaDo diemTiepTheo = dsToaDo[(i + 1) % soDinh]; 
            
            tongChuVi += ToaDo.khoangCach2ToaDo(diemHienTai, diemTiepTheo);
        }
        
        return tongChuVi;
    }

    public abstract double tinhDienTich();
}
