package BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3;

public class VuonThu {
    private int soChuongHienTai = 0;
    private int MAX_CHUONG = 20;
    private Chuong[] dsChuong;

    public VuonThu() {
        dsChuong = new Chuong[MAX_CHUONG];
    }

    // ham de test 
    public Chuong getChuongBangMa(int maChuong) {
        for (int i = 0; i < MAX_CHUONG; i++) {
            if (dsChuong[i] != null && dsChuong[i].getMaChuong() == maChuong) {
                return dsChuong[i];
            }
        }

        return null;
    }

    public void addChuong(int maChuong) {
        if (soChuongHienTai >= MAX_CHUONG) {
            System.out.println("So chuong trong vuon thu da day!");
            return;
        }

        for (int i = 0; i < MAX_CHUONG; i++) {
            if (dsChuong[i] == null) {
                dsChuong[i] = new Chuong(maChuong);
                soChuongHienTai++;
                return;
            }
        }
    }

    public void removeChuong(int maChuong) {
        for (int i = 0; i < MAX_CHUONG; i++) {
            if (dsChuong[i] != null && dsChuong[i].getMaChuong() == maChuong) {
                dsChuong[i] = null;
                soChuongHienTai--;
                return;
            }
        }
    }

    public void printVuonThuInfo() {
        System.out.println("\nSo chuong hien tai: " + soChuongHienTai);
        System.out.println("\nDANH SACH CAC CHUONG TRONG VUON THU: ");

        for (int i = 0; i < MAX_CHUONG; i++) {
            if (dsChuong[i] != null) {
                dsChuong[i].printChuongInfo();
            }
        }
    }
}
