package BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3;

import BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3.interfaces.Roarable;
import BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3.interfaces.Runable;

public class Ho extends DongVat implements Runable, Roarable {
    public Ho(int maConVat, String ten, String moTaRieng) {
        super(maConVat, "Ho", ten, "Chua son lam", moTaRieng, "Gràooo gràooo");
    }

    public void chay() {
        System.out.println("Dang chay!");
    }

    public void gam() {
        System.out.println("Dang gam!");
    }
}
