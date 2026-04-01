package BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3;

import BaiTapMonJava.BaiTapThucHanh.BTTH2_23521793.Bai_3.interfaces.Flyable;

public class ChimCuMeo extends DongVat implements Flyable {
    public ChimCuMeo(int maConVat, String ten, String moTaRieng) {
        super(maConVat, "Chim cu meo", ten, "Hoat dong ve dem", moTaRieng, "Toot-toot");
    }

    public void bay() {
        System.out.println("Dang bay!");
    }
}
